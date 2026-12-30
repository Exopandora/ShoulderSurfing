package com.github.exopandora.shouldersurfing.api.callback;

import com.github.exopandora.shouldersurfing.api.client.event.TickEvent;
import com.github.exopandora.shouldersurfing.api.client.event.handler.TickEventHandler;

/**
 * This interface can be used to extend any callback class to receive client ticks.
 *
 * @since 4.14.0
 * @deprecated Replace with {@link TickEventHandler}
 */
@Deprecated
public interface ITickableCallback {
	/**
	 * Invoked every client tick <b>after</b> Shoulder Surfing Reloaded has ticked
	 * @deprecated Replace with {@link TickEventHandler#handle(TickEvent)}
	 */
	@Deprecated
	void tick();
}
