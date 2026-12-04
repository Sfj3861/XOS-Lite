#![no_std]
#![no_main]

use core::panic::PanicInfo;

core::arch::global_asm!(include_str!("boot.S"));
core::arch::global_asm!(include_str!("vectors.S"));

/// First Rust function called by the architecture entry stub.
///
/// This is deliberately only an early bring-up placeholder. We do not yet
/// know the Galaxy A15 boot handoff, memory map, or debug UART configuration.
#[no_mangle]
pub extern "C" fn kernel_main() -> ! {
    halt()
}

/// Temporary sink for every exception vector.
///
/// This intentionally halts instead of attempting an unsafe exception return.
/// Proper context saving, syndrome decoding, and recovery will be implemented
/// after the boot contract and exception level are established.
#[no_mangle]
pub extern "C" fn xos_exception_unhandled() -> ! {
    halt()
}

#[panic_handler]
fn panic(_info: &PanicInfo) -> ! {
    halt()
}

/// Stop this CPU until an interrupt arrives. A real kernel halt path will
/// later coordinate with the scheduler and interrupt subsystem.
#[inline(always)]
fn halt() -> ! {
    loop {
        // SAFETY: WFE only waits for an event; it does not access memory.
        unsafe {
            core::arch::asm!("wfe", options(nomem, nostack, preserves_flags));
        }
    }
}
