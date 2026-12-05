//! Generic memory-map validation.
//!
//! This module deliberately does not define a physical memory layout for any
//! device. A future boot protocol must provide the regions to validate.

/// The purpose assigned to a memory region by the boot environment.
#[derive(Clone, Copy, Debug, Eq, PartialEq)]
pub enum RegionKind {
    /// Usable RAM that may eventually be managed by the kernel.
    Usable,
    /// Memory reserved by firmware, the bootloader, or the platform.
    Reserved,
    /// Memory-mapped device range.
    Device,
}

/// A half-open physical address range: [start, start + size).
#[derive(Clone, Copy, Debug, Eq, PartialEq)]
pub struct MemoryRegion {
    pub start: u64,
    pub size: u64,
    pub kind: RegionKind,
}

impl MemoryRegion {
    /// Returns the exclusive end address, rejecting zero-sized or overflowing
    /// regions.
    pub const fn checked_end(self) -> Result<u64, MapError> {
        if self.size == 0 {
            return Err(MapError::EmptyRegion);
        }

        match self.start.checked_add(self.size) {
            Some(end) => Ok(end),
            None => Err(MapError::AddressOverflow),
        }
    }
}

/// Errors found while validating a boot-provided memory map.
#[derive(Clone, Copy, Debug, Eq, PartialEq)]
pub enum MapError {
    EmptyRegion,
    AddressOverflow,
    OverlappingRegions,
}

/// Validate every region and ensure that no two ranges overlap.
///
/// The function does not require the input to be sorted. It uses a simple
/// O(n²) check, suitable for the small region counts expected from firmware
/// maps; a normalized/sorted representation can be added later.
pub fn validate_regions(regions: &[MemoryRegion]) -> Result<(), MapError> {
    for (index, region) in regions.iter().copied().enumerate() {
        let end = region.checked_end()?;

        for other in regions[..index].iter().copied() {
            let other_end = other.checked_end()?;

            if region.start < other_end && other.start < end {
                return Err(MapError::OverlappingRegions);
            }
        }
    }

    Ok(())
}

#[cfg(test)]
mod tests {
    use super::*;

    const fn region(start: u64, size: u64, kind: RegionKind) -> MemoryRegion {
        MemoryRegion { start, size, kind }
    }

    #[test]
    fn accepts_disjoint_regions_in_any_order() {
        let map = [
            region(0x8000, 0x1000, RegionKind::Usable),
            region(0x1000, 0x1000, RegionKind::Reserved),
            region(0x4000, 0x1000, RegionKind::Device),
        ];

        assert_eq!(validate_regions(&map), Ok(()));
    }

    #[test]
    fn rejects_empty_region() {
        let map = [region(0x1000, 0, RegionKind::Usable)];
        assert_eq!(validate_regions(&map), Err(MapError::EmptyRegion));
    }

    #[test]
    fn rejects_address_overflow() {
        let map = [region(u64::MAX - 3, 8, RegionKind::Usable)];
        assert_eq!(validate_regions(&map), Err(MapError::AddressOverflow));
    }

    #[test]
    fn rejects_partial_overlap() {
        let map = [
            region(0x1000, 0x2000, RegionKind::Usable),
            region(0x2fff, 0x1000, RegionKind::Reserved),
        ];

        assert_eq!(validate_regions(&map), Err(MapError::OverlappingRegions));
    }

    #[test]
    fn accepts_adjacent_regions() {
        let map = [
            region(0x1000, 0x1000, RegionKind::Usable),
            region(0x2000, 0x1000, RegionKind::Reserved),
        ];

        assert_eq!(validate_regions(&map), Ok(()));
    }
}
