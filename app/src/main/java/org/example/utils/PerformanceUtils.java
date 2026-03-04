package org.example.utils;

public class PerformanceUtils {

    /**
     * Measure the execution time of a Runnable.
     * @param runnable The Runnable to measure
     * @return Execution time in milliseconds
     */
    public static long measureTime(Runnable runnable) {
        long startTime = System.nanoTime();
        runnable.run();
        long endTime = System.nanoTime();
        return (endTime - startTime) / 1000000;
    }

    /**
     * Measure the memory usage of a Runnable.
     * Note: This is an estimation and might not be accurate.
     * @param runnable The Runnable to measure
     * @return Memory usage in bytes
     */
    public static long measureMemory(Runnable runnable) {
        Runtime runtime = Runtime.getRuntime();
        runtime.gc();
        long initialMemory = runtime.totalMemory() - runtime.freeMemory();
        runnable.run();
        long finalMemory = runtime.totalMemory() - runtime.freeMemory();
        return finalMemory - initialMemory;
    }

    /**
     * Run a task and print its execution time.
     * @param taskName Name of the task
     * @param runnable Task to execute
     */
    public static void profileTask(String taskName, Runnable runnable) {
        long time = measureTime(runnable);
        System.out.println(taskName + " execution time: " + time + " ms");
    }
}
