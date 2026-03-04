package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.example.utils.ArrayUtils;

class MergeSortTest {

    @Test
    void testMergeSortWithCounter() {
        int[] arr = {4, 3, 2, 1};
        long[] cnt = {0};
        int[] sorted = MergeSort.sort(arr, 0, arr.length - 1, cnt);
        
        assertArrayEquals(new int[]{1, 2, 3, 4}, sorted);
        assertEquals(6, cnt[0]);
    }

    @Test
    void testCountInversionsHelper() {
        assertEquals(6, MergeSort.countInversions(new int[]{4, 3, 2, 1}));
        assertEquals(0, MergeSort.countInversions(new int[]{1, 2, 3, 4}));
        assertEquals(1, MergeSort.countInversions(new int[]{2, 1, 3}));
    }
}
