/**
 * A utility class that provides various operations on arrays.
 */
public class ArrayOperations {
    
    /**
     * Reverses the elements of an integer array.
     * 
     * @param array The array to be reversed
     * @return A new array with elements in reverse order
     */
    public static int[] reverse(int[] array) {
        if (array == null) {
            return null;
        }
        
        int[] result = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[array.length - 1 - i];
        }
        return result;
    }
    
    /**
     * Calculates the sum of all elements in an integer array.
     * 
     * @param array The array to calculate the sum from
     * @return The sum of all elements in the array
     */
    public static int sum(int[] array) {
        if (array == null) {
            return 0;
        }
        
        int sum = 0;
        for (int value : array) {
            sum += value;
        }
        return sum;
    }
    
    /**
     * Sorts the elements of an integer array in ascending order.
     * Uses the bubble sort algorithm.
     * 
     * @param array The array to be sorted
     * @return A new sorted array
     */
    public static int[] sort(int[] array) {
        if (array == null) {
            return null;
        }
        
        // Create a copy of the array to avoid modifying the original
        int[] result = new int[array.length];
        System.arraycopy(array, 0, result, 0, array.length);
        
        // Bubble sort implementation
        for (int i = 0; i < result.length - 1; i++) {
            for (int j = 0; j < result.length - i - 1; j++) {
                if (result[j] > result[j + 1]) {
                    // Swap elements
                    int temp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = temp;
                }
            }
        }
        
        return result;
    }
    
    /**
     * Main method with example usage of the array operations.
     */
    public static void main(String[] args) {
        // Example array
        int[] numbers = {5, 2, 9, 1, 7, 3};
        
        // Demonstrate reverse operation
        System.out.println("Original array:");
        printArray(numbers);
        
        int[] reversed = reverse(numbers);
        System.out.println("\nReversed array:");
        printArray(reversed);
        
        // Demonstrate sum operation
        int total = sum(numbers);
        System.out.println("\nSum of elements: " + total);
        
        // Demonstrate sort operation
        int[] sorted = sort(numbers);
        System.out.println("\nSorted array:");
        printArray(sorted);
    }
    
    /**
     * Helper method to print an array.
     */
    private static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}