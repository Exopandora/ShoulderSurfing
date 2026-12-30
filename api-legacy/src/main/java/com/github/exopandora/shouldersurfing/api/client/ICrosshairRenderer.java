package com.github.exopandora.shouldersurfing.api.client;

import net.minecraft.world.entity.Entity;

/**
 * @deprecated Replace with {@link com.github.exopandora.shouldersurfing.api.client.renderer.ICrosshairRenderer}
 */
@Deprecated
public interface ICrosshairRenderer extends com.github.exopandora.shouldersurfing.api.client.renderer.ICrosshairRenderer {
	boolean doRenderCrosshair();
	
	boolean doRenderObstructionCrosshair();
	
	boolean doRenderObstructionIndicator();
	
	boolean isCrosshairDynamic(Entity entity);
}
