# XOS Kernel

The independent XOS kernel now has a freestanding Rust/AArch64 ELF build plus a small host-testable core library. This is still an early compile/test target, not a bootable phone image.

## Initial target

- Architecture: AArch64 (ARM64), target triple `aarch64-unknown-none`
- First device target: Samsung Galaxy A15 4G, MediaTek Helio G99 / MT6789
- Kernel design: provisional modular monolith
- Main implementation language: Rust
- Architecture entry and vector table: AArch64 assembly

## Current implementation

- Freestanding `no_std` kernel binary.
- Provisional `_start` assembly entry and 64 KiB bootstrap stack.
- Architectural 16-slot AArch64 exception vector table, aligned to 2 KiB.
- Temporary exception sink and panic halt loop.
- Linker script with no assumed physical load address.
- Host-testable `no_std` core library.
- Generic memory-region definitions and validation for empty, overflowing, and overlapping ranges.
- CI host tests, formatting/Clippy checks, AArch64 ELF build, and ELF inspection.

## Current limitations

- The entry stub is not based on a validated Galaxy A15 boot handoff.
- The exception vector table is linked but is not installed into VBAR_EL1.
- Exception context is not saved and exceptions are not decoded or recovered.
- No physical load address or boot image format has been selected.
- No MMU setup, physical allocator, interrupt controller, timer, scheduler, UART, or device drivers exist yet.
- Memory-map validation is generic; it does not discover RAM or reserve platform memory.
- The stub does not initialize platform hardware and must not be flashed to a phone.
- A successful ELF build proves compilation/linking only, not that the kernel boots.

## Next milestones

1. Confirm the cross-build and inspect the ELF.
2. Define a documented boot contract and test target.
3. Parse a selected boot-provided memory description and normalize its regions.
4. Establish safe exception-level setup and install the vector table.
5. Add physical page allocation and page-table management.
6. Investigate the MT6789 boot chain and hardware documentation before any device-specific image work.

Do not flash experimental images to the Galaxy A15. Device testing requires a validated boot path and a tested recovery procedure.
