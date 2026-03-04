package org.example.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ArrayUtilsTest {

    @Test
    void testGenerateRandomArray() {
        int size = 100;
        int min = 10;
        int max = 50;
        int[] arr = ArrayUtils.generateRandomArray(size, min, max);

        assertEquals(size, arr.length);
        for (int i : arr) {
            assertTrue(i >= min && i < max);
        }
    }

    @Test
    void testGenerateSortedArray() {
        int size = 10;
        int[] arr = ArrayUtils.generateSortedArray(size);

        assertEquals(size, arr.length);
        assertTrue(ArrayUtils.isSorted(arr));
        for (int i = 0; i < size; i++) {
            assertEquals(i, arr[i]);
        }
    }

    @Test
    void testGenerateReverseSortedArray() {
        int size = 10;
        int[] arr = ArrayUtils.generateReverseSortedArray(size);

        assertEquals(size, arr.length);
        assertFalse(size > 1 && ArrayUtils.isSorted(arr));
        for (int i = 0; i < size; i++) {
            assertEquals(size - 1 - i, arr[i]);
        }
    }

    @Test
    void testIsSorted() {
        assertTrue(ArrayUtils.isSorted(new int[]{1, 2, 3, 4, 5}));
        assertTrue(ArrayUtils.isSorted(new int[]{1, 1, 1, 1, 1}));
        assertTrue(ArrayUtils.isSorted(new int[]{1}));
        assertTrue(ArrayUtils.isSorted(new int[]{}));
        assertFalse(ArrayUtils.isSorted(new int[]{1, 2, 4, 3, 5}));
        assertFalse(ArrayUtils.isSorted(new int[]{5, 4, 3, 2, 1}));
    }

    @Test
    void testSwap() {
        int[] arr = {1, 2, 3};
        ArrayUtils.swap(arr, 0, 2);
        assertArrayEquals(new int[]{3, 2, 1}, arr);
    }
}
