# XOS Lite

**XOS Lite is the foundational edition and shared engineering baseline of the XOS operating-system family.** The long-term goal is an independent ARM64 mobile operating system with its own kernel, hardware abstraction layer, system services, native XUI, and XPS application system.

The first hardware target is the **Samsung Galaxy A15 4G (MediaTek Helio G99 / MT6789)**.

> **Project status:** early architecture and bring-up planning. XOS does not yet have a bootable kernel or a working mobile system image. The existing Android application prototype is only an earlier UI experiment; it is not the operating system and does not replace Android.

## XOS editions

- **XOS Lite:** minimal system profile; no bundled Python or JavaScript runtimes.
- **XOS:** standard profile, including Python and JavaScript runtimes.
- **XOS Plus:** extended profile and tools, also including those runtimes.

All editions are intended to share the same kernel, core interfaces, and foundational components. Their differences should be expressed through system profiles and optional components.

## Architecture

See [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) for the architecture, development milestones, and hardware constraints.

The independent kernel workspace begins in [kernel/](kernel/). It is currently documentation only; kernel implementation has not started.

## Previous Android prototype

The repository still contains an experimental Android application created during early UI exploration. It may be used as a visual reference, but it is not the boot path or foundation of the independent kernel. Do not treat its APK as an XOS operating-system release.

## Development principles

- Build and test a freestanding ARM64 kernel before attempting phone bring-up.
- Keep generic kernel code separate from MediaTek MT6789 platform support.
- Validate builds in emulation or suitable development hardware first.
- Do not flash experimental images to a personal phone without a verified build and tested recovery procedure.
- Do not claim hardware support until it has been demonstrated on the exact device.

## License

This project is distributed under the GNU General Public License v3.0. See [LICENSE](LICENSE).
