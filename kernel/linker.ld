/*
 * Generic link layout for compile validation only.
 *
 * The zero-based VMA is intentional: no physical load address has been
 * established for the Galaxy A15 boot chain. This ELF must not be flashed
 * or treated as a bootable image.
 */
ENTRY(_start)

SECTIONS
{
    . = 0;

    .text.boot : ALIGN(4096)
    {
        KEEP(*(.text.boot))
    }

    .text.vectors : ALIGN(2048)
    {
        KEEP(*(.text.vectors))
    }

    .text : ALIGN(4096)
    {
        *(.text .text.*)
    }

    .rodata : ALIGN(4096)
    {
        *(.rodata .rodata.*)
    }

    .data : ALIGN(4096)
    {
        *(.data .data.*)
    }

    .bss (NOLOAD) : ALIGN(4096)
    {
        __bss_start = .;
        *(.bss.stack)
        *(.bss .bss.*)
        *(COMMON)
        . = ALIGN(16);
        __bss_end = .;
    }

    /DISCARD/ :
    {
        *(.comment)
        *(.eh_frame*)
        *(.note .note.*)
    }
}
