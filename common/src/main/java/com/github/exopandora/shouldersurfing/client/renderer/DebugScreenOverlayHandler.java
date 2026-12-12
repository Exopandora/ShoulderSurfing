package com.github.exopandora.shouldersurfing.client.renderer;

import com.github.exopandora.shouldersurfing.api.client.IShoulderSurfing;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.debug.DebugGroups;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;

public class DebugScreenOverlayHandler {
	public static void appendDebugText(DebugScreenDisplayer displayer) {
		if (Minecraft.getInstance().getCameraEntity() != null) {
			var instance = IShoulderSurfing.getInstance();
			if (instance.isShoulderSurfing() && !Minecraft.getInstance().showOnlyReducedInfo() && instance.isCameraDecoupled()) {
				var camera = instance.getCamera();
				var direction = Direction.fromYRot(camera.getYRot());
				var axis = switch (direction) {
					case NORTH -> "Towards negative Z";
					case SOUTH -> "Towards positive Z";
					case WEST -> "Towards negative X";
					case EAST -> "Towards positive X";
					default -> "Invalid";
				};
				displayer.addFactToGroup(
					DebugGroups.POSITION,
					"Camera",
					fact -> fact.value(direction.toString())
						.text(" (")
						.value(axis)
						.text(") (")
						.formattedValue("%.1f", Mth.wrapDegrees(camera.getYRot()))
						.text(" / ")
						.formattedValue("%.1f", Mth.wrapDegrees(camera.getXRot()))
						.text(")")
				);
			}
		}
	}
}
