package com.tdeffectshider;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class TdEffectsHiderTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(TdEffectsHiderPlugin.class);
		RuneLite.main(args);
	}
}
