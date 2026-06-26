/**
 *  Java program to print an array recursively.
 */

package com.myprint;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating an array.
        int[] arr = {4, 7, 9, 0, 3, 2, 1, 5};

        // Calling the method to print the array.
        printArray(arr, 0);
    }

    // Method to print the array.
    public static void printArray(int[] arr, int index) {

        // Condition.
        if(index == arr.length) {
            return;
        }

        // Printing an element of array.
        System.out.print(arr[index] + " ");

        // Calling method again.
        printArray(arr, index + 1);
    }
}