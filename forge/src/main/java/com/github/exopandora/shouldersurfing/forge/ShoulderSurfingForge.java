package com.github.exopandora.shouldersurfing.forge;

import com.github.exopandora.shouldersurfing.ShoulderSurfingCommon;
import com.github.exopandora.shouldersurfing.client.InputHandler;
import com.github.exopandora.shouldersurfing.client.ShoulderSurfing;
import com.github.exopandora.shouldersurfing.client.gui.MapOverlayRenderer;
import com.github.exopandora.shouldersurfing.config.Config;
import com.github.exopandora.shouldersurfing.forge.event.ClientEventHandler;
import fuzs.forgeconfigapiport.forge.api.v6.NeoForgeConfigRegistry;
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;
import net.minecraftforge.client.event.MovementInputUpdateEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.client.gui.overlay.ForgeLayeredDraw;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.listener.Priority;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.IExtensionPoint.DisplayTest;
import net.minecraftforge.fml.ModLoader;
import net.minecraftforge.fml.ModLoadingStage;
import net.minecraftforge.fml.ModLoadingWarning;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig.Type;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.LoadingModList;
import net.minecraftforge.forgespi.language.IModInfo;

import java.util.Collections;
import java.util.List;

@Mod(ShoulderSurfingCommon.MOD_ID)
public class ShoulderSurfingForge {
	private final FMLJavaModLoadingContext modLoadingContext;
	
	public ShoulderSurfingForge(FMLJavaModLoadingContext modLoadingContext) {
		this.modLoadingContext = modLoadingContext;
		if (FMLEnvironment.dist.isClient()) {
			var modBusGroup = modLoadingContext.getModBusGroup();
			FMLClientSetupEvent.getBus(modBusGroup).addListener(this::clientSetup);
			ModConfigEvent.Loading.getBus(modBusGroup).addListener(this::modConfigLoadingEvent);
			ModConfigEvent.Reloading.getBus(modBusGroup).addListener(this::modConfigReloadingEvent);
			NeoForgeConfigRegistry.INSTANCE.register(ShoulderSurfingCommon.MOD_ID, Type.CLIENT, Config.CLIENT_SPEC);
			AddGuiOverlayLayersEvent.BUS.addListener(ClientEventHandler::modifyCrosshairPosition);
			RegisterKeyMappingsEvent.BUS.addListener(this::registerKeyMappingsEvent);
			AddGuiOverlayLayersEvent.BUS.addListener(this::addGuiOverlayLayersEvent);
		}
		modLoadingContext.registerExtensionPoint(DisplayTest.class, () -> new DisplayTest(() -> "ANY", (_, _) -> true));
	}
	
	@SuppressWarnings("UnstableApiUsage")
	public void clientSetup(FMLClientSetupEvent event) {
		TickEvent.ClientTickEvent.Pre.BUS.addListener(ClientEventHandler::clientTickEvent);
		MovementInputUpdateEvent.BUS.addListener(Priority.LOW, ClientEventHandler::movementInputUpdateEvent);
		ViewportEvent.ComputeCameraAngles.BUS.addListener(ClientEventHandler::computeCameraAnglesEvent);
		
		var modProperties = this.modLoadingContext.getContainer().getModInfo().getModProperties();
		var incompatibleModIds = (List<?>) modProperties.getOrDefault("incompatibleMods", Collections.emptyList());
		LoadingModList.getMods().stream()
			.filter(info -> incompatibleModIds.contains(info.getModId()))
			.map(ShoulderSurfingForge::createIncompatibleModWarning)
			.forEach(ModLoader::addWarning);
	}
	
	@SubscribeEvent
	public void modConfigLoadingEvent(ModConfigEvent.Loading event) {
		ShoulderSurfing.getInstance().init();
	}
	
	@SubscribeEvent
	public void modConfigReloadingEvent(ModConfigEvent.Reloading event) {
		if (ShoulderSurfingCommon.MOD_ID.equals(event.getConfig().getModId()) && event.getConfig().getType() == Type.CLIENT) {
			Config.onConfigReload();
		}
	}
	
	@SubscribeEvent
	public void registerKeyMappingsEvent(RegisterKeyMappingsEvent event) {
		event.register(InputHandler.CAMERA_LEFT);
		event.register(InputHandler.CAMERA_RIGHT);
		event.register(InputHandler.CAMERA_IN);
		event.register(InputHandler.CAMERA_OUT);
		event.register(InputHandler.CAMERA_UP);
		event.register(InputHandler.CAMERA_DOWN);
		event.register(InputHandler.SWAP_SHOULDER);
		event.register(InputHandler.TOGGLE_FIRST_PERSON);
		event.register(InputHandler.TOGGLE_THIRD_PERSON_FRONT);
		event.register(InputHandler.TOGGLE_THIRD_PERSON_BACK);
		event.register(InputHandler.FREE_LOOK);
		event.register(InputHandler.TOGGLE_CAMERA_COUPLING);
		event.register(InputHandler.TOGGLE_X_OFFSET_PRESETS);
		event.register(InputHandler.TOGGLE_Y_OFFSET_PRESETS);
		event.register(InputHandler.TOGGLE_Z_OFFSET_PRESETS);
		event.register(InputHandler.ENTER_FIRST_PERSON);
		event.register(InputHandler.ENTER_THIRD_PERSON_FRONT);
		event.register(InputHandler.ENTER_THIRD_PERSON_BACK);
		event.register(InputHandler.ENTER_SHOULDER_SURFING);
	}
	
	@SubscribeEvent
	public void addGuiOverlayLayersEvent(AddGuiOverlayLayersEvent event) {
		event.getLayeredDraw().addBelow(
			ForgeLayeredDraw.POST_SLEEP_STACK,
			MapOverlayRenderer.IDENTIFIER,
			ForgeLayeredDraw.DEMO_OVERLAY,
			(guiGraphicsExtractor, _) -> MapOverlayRenderer.extractMapOverlay(guiGraphicsExtractor)
		);
	}
	
	private static ModLoadingWarning createIncompatibleModWarning(IModInfo incompatibleMod) {
		var translationKey = ShoulderSurfingCommon.MOD_ID + ".modloadingissue.incompatiblemod";
		var modId = incompatibleMod.getModId();
		var modVersion = incompatibleMod.getVersion().toString();
		return new ModLoadingWarning(null, ModLoadingStage.VALIDATE, translationKey, ShoulderSurfingCommon.MOD_ID, modId, modVersion);
	}
}
