package org.example.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PerformanceUtilsTest {

    @Test
    void testMeasureTime() {
        long time = PerformanceUtils.measureTime(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        assertTrue(time >= 100);
    }

    @Test
    void testMeasureMemory() {
        long memory = PerformanceUtils.measureMemory(() -> {
            int[] arr = new int[1000000];
            for (int i = 0; i < arr.length; i++) {
                arr[i] = i;
            }
        });
        assertTrue(memory >= 0);
    }
}
