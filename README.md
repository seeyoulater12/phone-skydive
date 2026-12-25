# phone-skydive

Talk it taps Android

## Plan

An Android Kotlin app that lets you talk to your phone and have it act on what is on screen.

- **Accessibility Service** reads the screen (view tree / node text and bounds), taps elements, and types text on request.
- **Overlay push-to-talk**: a floating overlay button; hold to talk, release to send the command.
- **Brain: APEX** — free Gemini / Groq models decide the next action from the spoken command plus the current screen tree.
- **Safety**: always confirm before send / pay / delete (and other irreversible actions). Nothing irreversible runs without explicit confirmation.
- **Limits**: banking and other sensitive apps are blocked; personal install only (sideload / own device), not for distribution as a general automation tool.

## Skeleton

- `settings.gradle`, `build.gradle` — Gradle project setup.
- `app/src/main/AndroidManifest.xml` — declares the AccessibilityService.
- `app/src/main/java/com/example/phoneskydive/MainActivity.kt` — entry point.
- `app/src/main/java/com/example/phoneskydive/SkydiveAccessibilityService.kt` — stub that dumps the screen tree.
- `app/src/main/res/xml/accessibility_service_config.xml` — accessibility service configuration.
