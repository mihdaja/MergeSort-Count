package org.example.utils;

import java.util.Random;

public class ArrayUtils {

    private static final Random random = new Random();

    /**
     * Generates a random integer array.
     * @param size Size of the array
     * @param min Minimum value (inclusive)
     * @param max Maximum value (exclusive)
     * @return A random integer array
     */
    public static int[] generateRandomArray(int size, int min, int max) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(max - min) + min;
        }
        return arr;
    }

    /**
     * Generates a sorted integer array.
     * @param size Size of the array
     * @return A sorted integer array from 0 to size-1
     */
    public static int[] generateSortedArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = i;
        }
        return arr;
    }

    /**
     * Generates a reverse sorted integer array.
     * @param size Size of the array
     * @return A reverse sorted integer array from size-1 down to 0
     */
    public static int[] generateReverseSortedArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = size - 1 - i;
        }
        return arr;
    }

    /**
     * Checks if an integer array is sorted in ascending order.
     * @param arr The array to check
     * @return true if sorted, false otherwise
     */
    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Swaps two elements in an array.
     * @param arr The array
     * @param i Index of the first element
     * @param j Index of the second element
     */
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * Prints an array to the console.
     * @param arr The array to print
     */
    public static void printArray(int[] arr) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
