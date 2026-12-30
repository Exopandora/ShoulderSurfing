package com.github.exopandora.shouldersurfing.api.plugin;

import com.github.exopandora.shouldersurfing.api.callback.IAdaptiveItemCallback;
import com.github.exopandora.shouldersurfing.api.callback.ICameraCouplingCallback;
import com.github.exopandora.shouldersurfing.api.callback.ICameraEntityTransparencyCallback;
import com.github.exopandora.shouldersurfing.api.callback.ICameraRotationSetupCallback;
import com.github.exopandora.shouldersurfing.api.callback.IPlayerInputCallback;
import com.github.exopandora.shouldersurfing.api.callback.IPlayerStateCallback;
import com.github.exopandora.shouldersurfing.api.callback.ITargetCameraOffsetCallback;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputeCameraCouplingEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputeCameraEntityTransparencyEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputePlayerAimStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputePlayerAttackStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputePlayerInteractionStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputePlayerPickStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputePlayerRideBoatStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputePlayerUseItemStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputeTargetCameraOffsetEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ForceVanillaPlayerInputEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.SetupCameraRotationEventHandler;
import com.github.exopandora.shouldersurfing.api.event.IEventBus;
import net.minecraft.world.item.ItemStack;

import java.util.function.Predicate;

/**
 * @deprecated Replace with {@link IEventBus}
 */
@Deprecated
public interface IShoulderSurfingRegistrar {
	/**
	 * @deprecated Replace with {@link IEventBus#register(ComputePlayerAimStateEventHandler)}
	 */
	@Deprecated
	IShoulderSurfingRegistrar registerAdaptiveItemCallback(IAdaptiveItemCallback adaptiveItemCallback);
	
	/**
	 * @deprecated Replace with {@link IEventBus#register(ComputeCameraCouplingEventHandler)}
	 */
	@Deprecated
	IShoulderSurfingRegistrar registerCameraCouplingCallback(ICameraCouplingCallback cameraCouplingCallback);
	
	@Deprecated
	default IShoulderSurfingRegistrar registerAdaptiveItemCallback(Predicate<ItemStack> predicate) {
		return this.registerAdaptiveItemCallback((minecraft, entity) -> predicate.test(entity.getMainHandItem()) || predicate.test(entity.getOffhandItem()));
	}
	
	/**
	 * @deprecated Replace with {@link IEventBus#register(ComputeTargetCameraOffsetEventHandler)}
	 */
	@Deprecated
	IShoulderSurfingRegistrar registerTargetCameraOffsetCallback(ITargetCameraOffsetCallback targetCameraOffsetCallback);
	
	/**
	 * @deprecated Replace with {@link IEventBus#register(ComputeCameraEntityTransparencyEventHandler)}
	 */
	@Deprecated
	IShoulderSurfingRegistrar registerCameraEntityTransparencyCallback(ICameraEntityTransparencyCallback cameraEntityTransparencyCallback);
	
	/**
	 * @deprecated Replace with {@link IEventBus#register(ComputePlayerAttackStateEventHandler)},
	 *     {@link IEventBus#register(ComputePlayerInteractionStateEventHandler)},
	 *     {@link IEventBus#register(ComputePlayerPickStateEventHandler)},
	 *     {@link IEventBus#register(ComputePlayerUseItemStateEventHandler)} and
	 *     {@link IEventBus#register(ComputePlayerRideBoatStateEventHandler)}
	 */
	@Deprecated
	IShoulderSurfingRegistrar registerPlayerStateCallback(IPlayerStateCallback callback);
	
	/**
	 * @deprecated Replace with {@link IEventBus#register(SetupCameraRotationEventHandler)}
	 */
	@Deprecated
	IShoulderSurfingRegistrar registerCameraRotationSetupCallback(ICameraRotationSetupCallback callback);
	
	/**
	 * @deprecated Replace with {@link IEventBus#register(ForceVanillaPlayerInputEventHandler)}
	 */
	@Deprecated
	IShoulderSurfingRegistrar registerPlayerInputCallback(IPlayerInputCallback callback);
}
