package com.github.exopandora.shouldersurfing.mixin;

import com.github.exopandora.shouldersurfing.api.client.IShoulderSurfing;
import com.github.exopandora.shouldersurfing.api.client.Perspective;
import net.minecraft.client.CameraType;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.client.gui.components.debug.DebugScreenEntryList;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
class HudMixin {
	@Shadow
	private @Final Minecraft minecraft;
	
	@Shadow
	private float scopeScale;
	
	@Redirect(
		method = "extractCrosshair",
		at = @At(
			value = "INVOKE",
			target = "net/minecraft/client/CameraType.isFirstPerson()Z"
		)
	)
	private boolean isCrosshairVisible(CameraType cameraType) {
		return IShoulderSurfing.getInstance().getCrosshairRenderer().isCrosshairVisible();
	}
	
	@Redirect(
		method = "extractCrosshair",
		at = @At(
			value = "INVOKE",
			target = "net/minecraft/client/gui/components/debug/DebugScreenEntryList.isCurrentlyEnabled(Lnet/minecraft/resources/ResourceKey;)Z"
		)
	)
	private boolean isCrosshairVisible(DebugScreenEntryList debugScreenEntryList, ResourceKey<DebugScreenEntry> resourceKey) {
		return debugScreenEntryList.isCurrentlyEnabled(resourceKey) &&
			!IShoulderSurfing.getInstance().getCrosshairRenderer().isCrosshairDynamic();
	}
	
	@Redirect(
		method = "extractCameraOverlays",
		at = @At(
			value = "INVOKE",
			target = "net/minecraft/client/CameraType.isFirstPerson()Z"
		),
		require = 0
	)
	private boolean isFirstPerson(CameraType cameraType) {
		return cameraType.isFirstPerson() || Perspective.SHOULDER_SURFING == Perspective.current() && this.minecraft.player.isScoping();
	}
	
	@Inject(
		method = "update",
		at = @At("HEAD"),
		cancellable = true
	)
	private void update(DeltaTracker deltaTracker, CallbackInfo ci) {
		LocalPlayer player = this.minecraft.player;
		if (player != null && Perspective.SHOULDER_SURFING == Perspective.current() && player.isScoping()) {
			this.scopeScale = Mth.lerp(0.5F * deltaTracker.getGameTimeDeltaTicks(), this.scopeScale, 1.125F);
			ci.cancel();
		}
	}
}
