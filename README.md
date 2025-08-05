# Java Array Operations

A simple Java utility library that provides common operations for arrays.

## Features

- **Reverse Array**: Reverses the order of elements in an array
- **Sum Elements**: Calculates the sum of all elements in an array
- **Sort Array**: Sorts the elements of an array in ascending order

## Usage

```java
// Create an array
int[] numbers = {5, 2, 9, 1, 7, 3};

// Reverse the array
int[] reversed = ArrayOperations.reverse(numbers);
// Result: [3, 7, 1, 9, 2, 5]

// Calculate sum of elements
int sum = ArrayOperations.sum(numbers);
// Result: 27

// Sort the array
int[] sorted = ArrayOperations.sort(numbers);
// Result: [1, 2, 3, 5, 7, 9]
```

## How to Run

1. Compile the Java file:
   ```
   javac src/ArrayOperations.java
   ```

2. Run the example program:
   ```
   java -cp src ArrayOperations
   ```

## Implementation Details

- All operations return new arrays without modifying the original input
- The sort implementation uses the bubble sort algorithm
- Null inputs are handled gracefully