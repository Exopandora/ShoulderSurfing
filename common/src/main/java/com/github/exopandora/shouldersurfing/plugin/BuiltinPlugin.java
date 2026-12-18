package com.github.exopandora.shouldersurfing.plugin;

import com.github.exopandora.shouldersurfing.ShoulderSurfingCommon;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputeCameraEntityTransparencyEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputeTemporaryFirstPersonStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.PerspectiveChangedEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.TickEventHandler;
import com.github.exopandora.shouldersurfing.api.event.IEventBus;
import com.github.exopandora.shouldersurfing.api.plugin.IShoulderSurfingPlugin;
import com.github.exopandora.shouldersurfing.client.event.handler.CameraEntityDeltaMovementTickEventHandler;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputeCameraCouplingEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputeCameraDragEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputeCameraEntityTransparencyEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputeCameraSwayEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputePlayerAimStateEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputePlayerAttackStateEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputePlayerInteractionStateEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputePlayerPickStateEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputePlayerRideBoatStateEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputePlayerUseItemStateEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputeTargetCameraOffsetEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.ComputeTemporaryFirstPersonStateEventHandlerImpl;
import com.github.exopandora.shouldersurfing.client.event.handler.SetupCameraRotationEventHandlerImpl;
import com.github.exopandora.shouldersurfing.compat.Mods;
import com.github.exopandora.shouldersurfing.compat.cobblemon.event.handler.CobblemonEventHandler;
import com.github.exopandora.shouldersurfing.compat.create.event.handler.CreateModEventHandler;
import com.github.exopandora.shouldersurfing.compat.createfly.event.handler.CreateFlyModEventHandler;
import com.github.exopandora.shouldersurfing.compat.curios.event.handler.ICuriosEventHandler;
import org.apache.commons.lang3.StringUtils;

import java.util.ServiceLoader;

public class BuiltinPlugin implements IShoulderSurfingPlugin {
	@Override
	public void register(IEventBus eventBus) {
		eventBus.register(ComputePlayerAimStateEventHandlerImpl.INSTANCE);
		eventBus.register(2000, SetupCameraRotationEventHandlerImpl.INSTANCE);
		eventBus.register(ComputeCameraCouplingEventHandlerImpl.INSTANCE);
		eventBus.register(1000, ComputeCameraEntityTransparencyEventHandlerImpl.INSTANCE);
		eventBus.register(1500, (TickEventHandler) ComputeCameraEntityTransparencyEventHandlerImpl.Climbing.INSTANCE);
		eventBus.register(1500, (ComputeCameraEntityTransparencyEventHandler) ComputeCameraEntityTransparencyEventHandlerImpl.Climbing.INSTANCE);
		eventBus.register(2000, (TickEventHandler) ComputeCameraEntityTransparencyEventHandlerImpl.Aiming.INSTANCE);
		eventBus.register(2000, (ComputeCameraEntityTransparencyEventHandler) ComputeCameraEntityTransparencyEventHandlerImpl.Aiming.INSTANCE);
		eventBus.register(0, ComputePlayerAttackStateEventHandlerImpl.Pre.INSTANCE);
		eventBus.register(2000, ComputePlayerAttackStateEventHandlerImpl.Post.INSTANCE);
		eventBus.register(0, ComputePlayerInteractionStateEventHandlerImpl.Pre.INSTANCE);
		eventBus.register(2000, ComputePlayerInteractionStateEventHandlerImpl.Post.INSTANCE);
		eventBus.register(0, ComputePlayerPickStateEventHandlerImpl.Pre.INSTANCE);
		eventBus.register(2000, ComputePlayerPickStateEventHandlerImpl.Post.INSTANCE);
		eventBus.register(ComputePlayerRideBoatStateEventHandlerImpl.INSTANCE);
		eventBus.register(0, ComputePlayerUseItemStateEventHandlerImpl.Pre.INSTANCE);
		eventBus.register(2000, ComputePlayerUseItemStateEventHandlerImpl.Post.INSTANCE);
		eventBus.register(-10000, ComputeTargetCameraOffsetEventHandlerImpl.CameraDistanceAttribute.INSTANCE);
		eventBus.register(-9000, ComputeTargetCameraOffsetEventHandlerImpl.CameraDistanceAttributePassenger.INSTANCE);
		eventBus.register(-8000, ComputeTargetCameraOffsetEventHandlerImpl.PassengerModifiersAndMultipliers.INSTANCE);
		eventBus.register(-7000, ComputeTargetCameraOffsetEventHandlerImpl.SprintingModifiersAndMultipliers.INSTANCE);
		eventBus.register(-6000, ComputeTargetCameraOffsetEventHandlerImpl.AimingModifiersAndMultipliers.INSTANCE);
		eventBus.register(-5000, ComputeTargetCameraOffsetEventHandlerImpl.FallFlyingModifiersAndMultipliers.INSTANCE);
		eventBus.register(-4000, ComputeTargetCameraOffsetEventHandlerImpl.ClimbingModifiersAndMultipliers.INSTANCE);
		eventBus.register(-3000, ComputeTargetCameraOffsetEventHandlerImpl.CenterWhenLookingDown.INSTANCE);
		eventBus.register(2000, ComputeTargetCameraOffsetEventHandlerImpl.DynamicOffsets.INSTANCE);
		eventBus.register(3000, ComputeTargetCameraOffsetEventHandlerImpl.EntityScale.INSTANCE);
		eventBus.register(4000, ComputeTargetCameraOffsetEventHandlerImpl.OffsetLimits.INSTANCE);
		eventBus.register((ComputeTemporaryFirstPersonStateEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenAiming.INSTANCE);
		eventBus.register((PerspectiveChangedEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenAiming.INSTANCE);
		eventBus.register((TickEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenAiming.INSTANCE);
		eventBus.register((ComputeTemporaryFirstPersonStateEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenClimbing.INSTANCE);
		eventBus.register((PerspectiveChangedEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenClimbing.INSTANCE);
		eventBus.register((TickEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenClimbing.INSTANCE);
		eventBus.register((ComputeTemporaryFirstPersonStateEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenFallFlying.INSTANCE);
		eventBus.register((PerspectiveChangedEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenFallFlying.INSTANCE);
		eventBus.register((TickEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenFallFlying.INSTANCE);
		eventBus.register((ComputeTemporaryFirstPersonStateEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenInConstrainedSpace.INSTANCE);
		eventBus.register((PerspectiveChangedEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenInConstrainedSpace.INSTANCE);
		eventBus.register((TickEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenInConstrainedSpace.INSTANCE);
		eventBus.register((ComputeTemporaryFirstPersonStateEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenIndoors.INSTANCE);
		eventBus.register((PerspectiveChangedEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenIndoors.INSTANCE);
		eventBus.register((TickEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenIndoors.INSTANCE);
		eventBus.register((ComputeTemporaryFirstPersonStateEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenPassenger.INSTANCE);
		eventBus.register((PerspectiveChangedEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenPassenger.INSTANCE);
		eventBus.register((TickEventHandler) ComputeTemporaryFirstPersonStateEventHandlerImpl.WhenPassenger.INSTANCE);
		eventBus.register(ComputeCameraSwayEventHandlerImpl.INSTANCE);
		eventBus.register(ComputeCameraDragEventHandlerImpl.INSTANCE);
		eventBus.register(CameraEntityDeltaMovementTickEventHandler.INSTANCE);
		registerCompatibilityEventHandlers(Mods.CREATE, () ->
			eventBus.register(2000, CreateModEventHandler.INSTANCE)
		);
		registerCompatibilityEventHandlers(Mods.CREATE_FLY, () ->
			eventBus.register(2000, CreateFlyModEventHandler.INSTANCE)
		);
		registerCompatibilityEventHandlers(Mods.CURIOS, () ->
			ServiceLoader.load(ICuriosEventHandler.class).findFirst().ifPresent(eventBus::register)
		);
		registerCompatibilityEventHandlers(Mods.COBBLEMON, () -> {
			eventBus.register(CobblemonEventHandler.INSTANCE::computePlayerAimState);
			if (CobblemonEventHandler.isRidingSupported()) {
				eventBus.register(500, CobblemonEventHandler.INSTANCE::preSetupCameraRotation);
				eventBus.register(1500, CobblemonEventHandler.INSTANCE::postSetupCameraRotation);
				eventBus.register(CobblemonEventHandler.INSTANCE::forceVanillaPlayerInput);
				eventBus.register(CobblemonEventHandler.INSTANCE::computePlayerRideBoatState);
				eventBus.register(Integer.MIN_VALUE, CobblemonEventHandler.INSTANCE::computeCameraSway);
			}
		});
	}
	
	private static void registerCompatibilityEventHandlers(Mods mod, Runnable runnable) {
		if (mod.isLoaded()) {
			var modName = StringUtils.capitalize(mod.name().toLowerCase());
			try {
				ShoulderSurfingCommon.LOGGER.info("Registering compatibility callback for {}", modName);
				runnable.run();
			} catch (Throwable t) {
				ShoulderSurfingCommon.LOGGER.error("Failed to load compatibility callback for {}", modName, t);
			}
		}
	}
}
