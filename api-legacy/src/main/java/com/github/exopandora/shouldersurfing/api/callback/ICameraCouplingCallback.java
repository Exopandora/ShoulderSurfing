package com.github.exopandora.shouldersurfing.api.callback;

import com.github.exopandora.shouldersurfing.api.client.event.ComputeCameraCouplingEvent;
import com.github.exopandora.shouldersurfing.api.client.event.ComputeCameraEntityTransparencyEvent;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputeCameraCouplingEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputeCameraEntityTransparencyEventHandler;
import net.minecraft.client.Minecraft;

/**
 * This callback can be used to implement custom camera coupling rules.
 * The final result is calculated from all partial results using a logical OR.
 *
 * @since 4.11.0
 * @deprecated Replace with {@link ComputeCameraCouplingEventHandler}
 */
@Deprecated
public interface ICameraCouplingCallback {
	/**
	 *
	 * @param minecraft The Minecraft instance
	 * @return <code>true</code> if the camera should be coupled, <code>false</code> if the camera can be decoupled
	 * @since 4.11.0
	 * @deprecated Replace with {@link ComputeCameraCouplingEventHandler#handle(ComputeCameraCouplingEvent)}
	 */
	@Deprecated
	boolean isForcingCameraCoupling(Minecraft minecraft);
}
