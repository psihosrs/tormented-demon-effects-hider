package com.tdeffectshider;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("tdeffectshider")
public interface TdEffectsHiderConfig extends Config
{
	@ConfigItem(
		keyName = "hideBodyFire",
		name = "Body fire (shield)",
		description = "Hide the swirling fire shield spotanim on Tormented Demons (the main eye-strain).",
		position = 1
	)
	default boolean hideBodyFire()
	{
		return true;
	}

	@ConfigItem(
		keyName = "hideShieldRestore",
		name = "Shield re-activation",
		description = "Hide the fire flash when the demon restores its shield after a prayer/style swap.",
		position = 2
	)
	default boolean hideShieldRestore()
	{
		return true;
	}

	@ConfigItem(
		keyName = "hideMelee",
		name = "Melee swipe",
		description = "Hide the trail from the demon's melee attack.",
		position = 3
	)
	default boolean hideMelee()
	{
		return false;
	}

	@ConfigItem(
		keyName = "hideDeath",
		name = "Death burn",
		description = "Hide the fire spotanim when the demon dies.",
		position = 4
	)
	default boolean hideDeath()
	{
		return false;
	}

	@ConfigItem(
		keyName = "hideExplosion",
		name = "Fireball flash",
		description = "Hide the fire flash on the demon itself when it casts its fireball special (the flying fireballs stay visible).",
		position = 5
	)
	default boolean hideExplosion()
	{
		return false;
	}

	@ConfigItem(
		keyName = "hideSummon",
		name = "Spawn effect",
		description = "Hide the fire spotanim when the demon spawns in (e.g. after a kill).",
		position = 6
	)
	default boolean hideSummon()
	{
		return false;
	}
}
