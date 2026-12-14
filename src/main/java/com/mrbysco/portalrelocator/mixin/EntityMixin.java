package com.mrbysco.portalrelocator.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mrbysco.portalrelocator.config.PortalConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public class EntityMixin {
	@ModifyExpressionValue(
			method = "handleNetherPortal",
			at = @At(value = "INVOKE",
					target = "Lnet/minecraft/server/MinecraftServer;getLevel(Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/server/level/ServerLevel;"))
	private ServerLevel PortalRelocation$handleNetherPortal(ServerLevel originalDimension, @Local(ordinal = 0) ServerLevel serverlevel) {
		ResourceLocation targetDimension = PortalConfig.findNetherRedirect(serverlevel.dimension().location());
		if (targetDimension == null) return originalDimension;

		ServerLevel dest = serverlevel.getServer().getLevel(ResourceKey.create(Registries.DIMENSION, targetDimension));
		return dest != null ? dest : originalDimension;
	}
}
