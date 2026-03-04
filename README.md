# ADS-Template (Algorithms and Data Structures Template)

A lightweight Java template project for implementing and benchmarking algorithms and data structures. This project is pre-configured with Gradle and includes utility classes for array manipulation and performance profiling.

## Project Structure

- `app/src/main/java/org/example/App.java`: Main entry point.
- `app/src/main/java/org/example/utils/ArrayUtils.java`: Utilities for generating, checking, and manipulating arrays.
- `app/src/main/java/org/example/utils/PerformanceUtils.java`: Utilities for measuring execution time and memory usage.

## Features

### ArrayUtils

The `ArrayUtils` class provides static methods for common array operations:

- **Generation**:
  - `generateRandomArray(int size, int min, int max)`: Creates an array of a given size with random integers within a range.
  - `generateSortedArray(int size)`: Creates an array sorted in ascending order (0 to size-1).
  - `generateReverseSortedArray(int size)`: Creates an array sorted in descending order (size-1 to 0).
- **Validation & Manipulation**:
  - `isSorted(int[] arr)`: Checks if an array is sorted in ascending order.
  - `swap(int[] arr, int i, int j)`: Swaps two elements at specified indices.
  - `printArray(int[] arr)`: Prints the array elements to the console.

### PerformanceUtils

The `PerformanceUtils` class helps in benchmarking your algorithms:

- `measureTime(Runnable runnable)`: Returns the execution time of a task in milliseconds.
- `measureMemory(Runnable runnable)`: Provides an estimated memory usage of a task in bytes.
- `profileTask(String taskName, Runnable runnable)`: Executes a task and prints its execution time to the console.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 11 or higher.
- Gradle (included via Gradle Wrapper).

### Running the Application

To run the main application:

```bash
./gradlew run
```

### Running Tests

To execute the unit tests:

```bash
./gradlew test
```

## Usage Example

You can use the utilities in your `App.java` or other classes like this:

```java
import org.example.utils.ArrayUtils;
import org.example.utils.PerformanceUtils;

public class MyAlgorithm {
    public static void main(String[] args) {
        int[] data = ArrayUtils.generateRandomArray(10000, 0, 100000);
        
        PerformanceUtils.profileTask("My Sorting Algorithm", () -> {
            // Your algorithm implementation here
            java.util.Arrays.sort(data);
        });

        if (ArrayUtils.isSorted(data)) {
            System.out.println("Array is successfully sorted!");
        }
    }
}
```

## License

This project is licensed under the MIT License - see the LICENSE file for details (if applicable).
