/*
 * Temporary AArch64 entry stub.
 *
 * This is a link/build scaffold, NOT a validated phone boot entry point.
 * The actual entry contract, exception level, MMU state, core parking,
 * stack handoff, and image placement must be defined for the chosen loader.
 */

.section .text.boot, "ax"
.align  4
.global _start
.type   _start, %function

_start:
    ldr     x0, =__stack_top
    mov     sp, x0
    bl      kernel_main

1:
    wfe
    b       1b

.size _start, . - _start

.section .bss.stack, "aw", %nobits
.align  12
.global __stack_bottom
__stack_bottom:
    .skip   65536
.global __stack_top
__stack_top:
