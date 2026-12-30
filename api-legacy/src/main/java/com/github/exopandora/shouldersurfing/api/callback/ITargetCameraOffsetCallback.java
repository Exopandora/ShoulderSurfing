package com.github.exopandora.shouldersurfing.api.callback;

import com.github.exopandora.shouldersurfing.api.client.IShoulderSurfing;
import com.github.exopandora.shouldersurfing.api.client.event.ComputeTargetCameraOffsetEvent;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputeTargetCameraOffsetEventHandler;
import net.minecraft.world.phys.Vec3;

/**
 * This callback can be used to implement custom target camera offsets.
 * There are two distinct methods, invoked at different time steps of the camera offset calculation.
 * Both methods provide a default NOP implementation.
 *
 * @since 4.1.0
 * @deprecated Replace with {@link ComputeTargetCameraOffsetEventHandler}
 */
@Deprecated
public interface ITargetCameraOffsetCallback {
	/**
	 * @param instance      The IShoulderSurfing instance
	 * @param targetOffset  The target offset for the camera
	 * @param defaultOffset The default offset for the camera, without any prior modifications
	 * @return The modified target offset for the camera
	 * @since 4.1.0
	 * @deprecated Replace with {@link ComputeTargetCameraOffsetEventHandler#handle(ComputeTargetCameraOffsetEvent)}
	 */
	@Deprecated
	default Vec3 pre(IShoulderSurfing instance, Vec3 targetOffset, Vec3 defaultOffset) {
		return targetOffset;
	}
	
	/**
	 * @param instance      The IShoulderSurfing instance
	 * @param targetOffset  The target offset for the camera, after offset multipliers have been applied
	 * @param defaultOffset The default offset for the camera, without any prior modifications
	 * @return The modified target offset for the camera
	 * @since 4.1.0
	 * @deprecated Replace with {@link ComputeTargetCameraOffsetEventHandler#handle(ComputeTargetCameraOffsetEvent)}
	 */
	@Deprecated
	default Vec3 post(IShoulderSurfing instance, Vec3 targetOffset, Vec3 defaultOffset) {
		return targetOffset;
	}
}
