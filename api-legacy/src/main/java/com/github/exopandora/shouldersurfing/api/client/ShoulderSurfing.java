package com.github.exopandora.shouldersurfing.api.client;

import com.github.exopandora.shouldersurfing.legacy.adapter.ShoulderSurfingLegacyAdapter;

/**
 * @deprecated Replace with {@link IShoulderSurfing}
 */
@Deprecated
public class ShoulderSurfing {
	private static final IShoulderSurfing ADAPTER = new ShoulderSurfingLegacyAdapter();
	
	/**
	 * @deprecated Replace with {@link IShoulderSurfing#getInstance()}
	 */
	@Deprecated
	public static IShoulderSurfing getInstance() {
		return ADAPTER;
	}
}
