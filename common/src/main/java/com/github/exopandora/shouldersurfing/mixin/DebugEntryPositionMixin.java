package com.github.exopandora.shouldersurfing.mixin;

import com.github.exopandora.shouldersurfing.client.renderer.DebugScreenOverlayHandler;
import net.minecraft.client.gui.components.debug.DebugEntryPosition;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugEntryPosition.class)
class DebugEntryPositionMixin {
	@Inject(
		method = "display",
		at = @At(
			value = "INVOKE",
			target = "net/minecraft/client/gui/components/debug/DebugScreenDisplayer.addFactToGroup(Lnet/minecraft/client/gui/components/debug/DebugGroup;Ljava/lang/String;Ljava/util/function/Consumer;)V",
			shift = Shift.AFTER
		),
		slice = @Slice(
			from = @At(
				value = "CONSTANT",
				args = "stringValue=Facing"
			),
			to = @At(
				value = "CONSTANT",
				args = "stringValue=Dimension"
			)
		)
	)
	private void display(
		DebugScreenDisplayer displayer,
		@Nullable Level serverOrClientLevel,
		@Nullable LevelChunk clientChunk,
		@Nullable LevelChunk serverChunk,
		CallbackInfo ci
	) {
		DebugScreenOverlayHandler.appendDebugText(displayer);
	}
}
