package com.github.exopandora.shouldersurfing.api.client;

/**
 * @deprecated Replace with {@link com.github.exopandora.shouldersurfing.api.client.renderer.ICameraEntityRenderer}
 */
@Deprecated
public interface ICameraEntityRenderer extends com.github.exopandora.shouldersurfing.api.client.renderer.ICameraEntityRenderer {
	@Override
	boolean isRenderingCameraEntity();
	
	@Override
	float getCameraEntityAlpha();
	
	@Override
	int getCameraEntityAlphaAsInt();
}
