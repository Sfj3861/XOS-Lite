# XOS Lite

**XOS Lite** is the lightweight edition of the XOS project. The first prototype is an Android application that provides an initial XOS-style home screen and a small set of built-in tools.

> **Project status:** early preview / experimental prototype. This is not a standalone operating system and does not replace Android.

## Current prototype

- XOS Lite home screen
- Local notes with persistent storage
- Basic four-operation calculator
- X Store placeholder screen
- Android document picker entry point
- Basic settings and version information

## Planned components

- XUI: native XOS interface layer
- XPS: X Package System and package installer
- X Store: application catalogue and distribution
- Dedicated file manager
- More built-in applications

## Edition policy

XOS Lite is intended to omit bundled Python and JavaScript runtimes to keep the base installation small. Apps that require those runtimes will not be supported by Lite. The standard XOS and XOS Plus editions are planned to include them.

## Build

Open this repository in Android Studio and let Gradle sync. Build and run the `app` configuration on an Android device or emulator.

- Android Gradle Plugin: 8.7.3
- Kotlin: 2.0.21
- Compile SDK: 35
- Minimum Android version: Android 8.0 (API 26)

## License

This project is distributed under the GNU General Public License v3.0. See [LICENSE](LICENSE).

## Disclaimer

This is an experimental project under active development. Features described as planned are not implemented yet.
