package com.github.exopandora.shouldersurfing.fabric.mixin;

import com.github.exopandora.shouldersurfing.client.ShoulderSurfing;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
class HudMixin {
	@Inject(
		method = "extractCrosshair",
		at = @At("HEAD"),
		cancellable = true
	)
	private void preRenderCrosshair(final GuiGraphicsExtractor guiGraphics, CallbackInfo ci) {
		var crosshairRenderer = ShoulderSurfing.getInstance().getCrosshairRenderer();
		if (crosshairRenderer.isCrosshairVisible()) {
			crosshairRenderer.preRenderCrosshair(guiGraphics);
		} else {
			ci.cancel();
		}
	}
	
	@Inject(
		method = "extractCrosshair",
		at = @At("RETURN")
	)
	private void postRenderCrosshair(final GuiGraphicsExtractor guiGraphics, CallbackInfo ci) {
		ShoulderSurfing.getInstance().getCrosshairRenderer().postRenderCrosshair(guiGraphics);
	}
}
