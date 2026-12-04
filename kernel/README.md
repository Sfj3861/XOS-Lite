# XOS Kernel

This directory is reserved for the independent XOS kernel. The kernel is not implemented yet.

## Initial target

- Architecture: AArch64 (ARM64)
- First device target: Samsung Galaxy A15 4G, MediaTek Helio G99 / MT6789
- Kernel design: provisional modular monolith
- Main implementation language: Rust, with AArch64 assembly for entry code and limited C interoperability where justified

## Do not assume

- The Android/Linux kernel is not the XOS kernel.
- The previous Android app prototype is not a bootable OS.
- ARM64 compilation alone does not establish support for the Galaxy A15.
- No device-tree, boot-image, display, storage, or modem support is available merely by creating this directory.

## First implementation gate

Before adding device-specific boot code, document the boot protocol and execution state supplied to the kernel. Establish a reproducible cross-compilation environment and a safe emulator/development-board test target. Device flashing is explicitly out of scope until there is a verified build, exact hardware identification, and a tested recovery procedure.
