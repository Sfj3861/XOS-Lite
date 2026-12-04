/*
 * AArch64 exception vector table scaffold.
 *
 * The table has the architectural 16 x 128-byte layout and is aligned to
 * 2 KiB. It is not installed into VBAR_EL1 yet: doing so safely requires a
 * verified exception level and boot handoff contract.
 */
.section .text.vectors, "ax"
.balign 2048
.global xos_exception_vectors
.type xos_exception_vectors, %function

.macro VECTOR_SLOT
    b       xos_exception_unhandled
    .space  124
.endm

xos_exception_vectors:
    /* Current EL with SP0: Sync, IRQ, FIQ, SError */
    VECTOR_SLOT
    VECTOR_SLOT
    VECTOR_SLOT
    VECTOR_SLOT

    /* Current EL with SPx: Sync, IRQ, FIQ, SError */
    VECTOR_SLOT
    VECTOR_SLOT
    VECTOR_SLOT
    VECTOR_SLOT

    /* Lower EL using AArch64: Sync, IRQ, FIQ, SError */
    VECTOR_SLOT
    VECTOR_SLOT
    VECTOR_SLOT
    VECTOR_SLOT

    /* Lower EL using AArch32: Sync, IRQ, FIQ, SError */
    VECTOR_SLOT
    VECTOR_SLOT
    VECTOR_SLOT
    VECTOR_SLOT

.size xos_exception_vectors, . - xos_exception_vectors
