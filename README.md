# Aether Visuals

Client-side Fabric project for Minecraft 1.21.11.

## Current baseline
- Right Shift opens the custom Click GUI.
- Fullbright toggle (restores the previous gamma value when disabled).
- FPS Saver toggle (temporarily lowers particles and disables entity shadows, then restores prior settings).
- Compact HUD with brand and FPS counter.
- Theme accent color selector.
- Feature roadmap for item palette, free camera, viewmodel/hand animations, Auto Totem and Auto Pearl.

The roadmap entries are visibly marked as planned in the GUI; they are not represented as implemented features yet.

## Build
Requires JDK 21. GitHub Actions builds the remapped mod JAR on every push to `main`.

## Install
Put the built `aether-visuals-*.jar` in the `.minecraft/mods` folder together with Fabric API for Minecraft 1.21.11.

## Controls
- `Right Shift`: open/close Click GUI
- `Escape`: close Click GUI

## Project
- Minecraft: 1.21.11
- Loader: Fabric
- Java bytecode target: 21
