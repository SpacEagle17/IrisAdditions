package com.spaceagle17.irisadditions.gpu;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GpuVendorTest {
    @Test
    void readsVendorNames() {
        assertEquals(GpuVendor.AMD, GpuVendor.fromName("ATI Technologies Inc."));
        assertEquals(GpuVendor.AMD, GpuVendor.fromName("AMD"));
        // "Corporation" must not count as ATI
        assertEquals(GpuVendor.NVIDIA, GpuVendor.fromName("NVIDIA Corporation"));
        assertEquals(GpuVendor.INTEL, GpuVendor.fromName("Intel"));
        assertEquals(GpuVendor.OTHER, GpuVendor.fromName("Apple"));
    }
}
