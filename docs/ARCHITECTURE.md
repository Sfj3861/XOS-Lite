# XOS architecture

## Project direction

XOS is intended to become an independent operating system for ARM64 mobile devices. The first hardware target is the Samsung Galaxy A15 4G (MediaTek Helio G99 / MT6789).

The existing Android application prototype is historical UI experimentation only. It is not the operating system, is not the kernel, and is not part of the boot chain. Do not describe an APK as an XOS system image.

## Editions

XOS-Lite is the common source and engineering baseline for the XOS family:

- **XOS Lite:** minimal system profile; no bundled Python or JavaScript runtimes.
- **XOS:** standard profile, including Python and JavaScript runtimes.
- **XOS Plus:** extended profile and tools, also including those runtimes.

The editions should share the kernel, core ABI, hardware abstraction interfaces, and package foundations. Edition differences belong in selected system components and profiles, not forked kernels.

## Layering

1. **Boot integration:** platform boot handoff, image format, boot configuration, verified boot constraints, and recovery strategy.
2. **Kernel:** AArch64 exception level setup, exception vectors, MMU and memory management, interrupt controller, timers, scheduler, IPC, and system-call boundary.
3. **HAL and drivers:** SoC/platform support and device drivers behind stable kernel interfaces.
4. **System services:** storage, device management, networking, audio, graphics, security, and user/session services.
5. **XUI:** native graphical shell and UI framework.
6. **Applications and XPS:** native applications, package metadata, signing, permissions, installation, and updates.

## Kernel design

The initial design is a modular monolithic kernel. This is a provisional engineering choice, not a claim that the kernel already exists.

Keep architecture-specific code under `kernel/arch/aarch64` and platform-specific code under `kernel/platform/mediatek/mt6789`. Generic memory management, scheduling, synchronization, and IPC must not depend directly on a particular phone.

## First development milestones

1. Establish a reproducible AArch64 cross-build and a documented boot contract.
2. Build a minimal freestanding kernel and validate it in an emulator or suitable ARM64 development board.
3. Add exception handling, serial/debug output, and early memory management.
4. Investigate the Galaxy A15 4G boot chain and obtain reliable platform documentation before attempting device boot.
5. Bring up platform timers, interrupt controller, memory map, storage, display, and input incrementally.

## Hardware reality and safety

The Galaxy A15 4G is a complex vendor platform. A generic ARM64 kernel is not sufficient to boot it. Bootloader policy, device tree or equivalent hardware description, secure boot, proprietary firmware, PMIC, storage, display, modem, and vendor-specific peripherals all need investigation.

Do not flash experimental images, unlock/modify partitions, or replace the device boot image as part of early development. First validate builds off-device and document a tested recovery path. Never claim device compatibility until it has been demonstrated on the exact hardware revision.

## Language policy (provisional)

- Rust: preferred for new kernel subsystems where the platform/toolchain permits.
- AArch64 assembly: reset/entry and tightly controlled CPU-specific routines.
- C: only where required for low-level interfaces, vendor code, or interoperability.
- C++: candidate for XUI and selected user-space components, not the initial kernel core.
- Python and JavaScript: optional user-space runtimes in XOS and XOS Plus, excluded from XOS Lite.

These choices can be revised as the boot environment, toolchain, and hardware constraints become known.
