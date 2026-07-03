# Tormented Demon Effects Hider

A RuneLite plugin that hides the eye-straining fire effects on **Tormented Demons**, so you can grind them (especially long Slayer tasks) without the constant flashing fire burning your eyes.

The demon's fire is drawn with several separate spot animations. This plugin removes the ones you choose, each frame, so they never flash on screen — while leaving the demon, its attacks and the rest of the scene untouched.

## What it hides

Each effect has its own toggle, so you can hide only what bothers you:

| Option | Default | Hides |
| --- | --- | --- |
| **Body fire (shield)** | On | The swirling fire shield vortex around the demon (the main offender). |
| **Shield re-activation** | On | The fire flash when the demon restores its shield after a prayer/style swap. |
| **Melee swipe** | Off | The trail from the demon's melee attack. |
| **Death burn** | Off | The fire when the demon dies. |
| **Fireball flash** | Off | The fire flash on the demon when it casts fireballs (the flying projectiles stay visible). |
| **Spawn effect** | Off | The fire when the demon spawns in (e.g. after a kill). |
| **Accuracy debuff** | Off | The accuracy-debuff effect. |

## Notes

- This is a purely cosmetic client-side plugin. It only stops drawing spot animations that are already on your screen — it sends nothing to the server and gives no gameplay advantage.
- The faint flames on the demon's body that **go out** when its shield drops are part of the demon's model, not a spot animation, so they are intentionally left alone — they double as a useful "100% accuracy" tell.

## Building

Standard RuneLite external plugin. Requires JDK 11.

```
./gradlew build
```

Run a development client with the plugin loaded:

```
./gradlew run
```
