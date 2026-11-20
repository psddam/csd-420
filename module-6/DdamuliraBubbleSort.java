
/*
 * Student: Peter Ddamulira
 * Course: CSD420 - Advanced Java Programming
 * Assignment: Module 6.2 - Generic Bubble Sort
 * Date: November 19, 2026
 *
 * Purpose:
 * Sort arrays using two generic bubble sort methods.
 * The first uses Comparable for natural ordering.
 * The second uses Comparator for custom ordering.
 *
 * Bubble sort compares neighboring elements and
 * swaps them when they are in the wrong order.
 */

import java.util.Arrays;
import java.util.Comparator;

public class DdamuliraBubbleSort {

    // Sort using the Comparable interface.
    public static <E extends Comparable<? super E>>
            void bubbleSort(E[] list) {

        for (int pass = 0; pass < list.length - 1; pass++) {
            boolean swapped = false;

            for (int i = 0; i < list.length - 1 - pass; i++) {
                if (list[i].compareTo(list[i + 1]) > 0) {
                    E temp = list[i];
                    list[i] = list[i + 1];
                    list[i + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    // Sort using the Comparator interface.
    public static <E> void bubbleSort(
            E[] list, Comparator<? super E> comparator) {

        for (int pass = 0; pass < list.length - 1; pass++) {
            boolean swapped = false;

            for (int i = 0; i < list.length - 1 - pass; i++) {
                if (comparator.compare(list[i], list[i + 1]) > 0) {
                    E temp = list[i];
                    list[i] = list[i + 1];
                    list[i + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    // Compare actual and expected results.
    private static <E> void checkTest(
            String testName, E[] actual, E[] expected) {

        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(
                    testName + " FAILED. Expected: "
                    + Arrays.toString(expected)
                    + ", Actual: " + Arrays.toString(actual));
        }

        System.out.println(testName + ": PASSED");
    }

    public static void main(String[] args) {

        System.out.println("CSD420 - Module 6.2");
        System.out.println("Generic Bubble Sort Testing");
        System.out.println("--------------------------------");

        // Test 1: Comparable with integers.
        Integer[] numbers = {45, 12, 89, 3, 27, 12};
        System.out.println("\nOriginal integers: "
                + Arrays.toString(numbers));

        bubbleSort(numbers);

        System.out.println("Ascending integers: "
                + Arrays.toString(numbers));

        checkTest("Test 1 - Comparable Integers",
                numbers, new Integer[]{3, 12, 12, 27, 45, 89});

        // Test 2: Comparable with strings.
        String[] languages = {"Python", "Java", "Ruby", "CSharp"};
        bubbleSort(languages);

        System.out.println("\nSorted languages: "
                + Arrays.toString(languages));

        checkTest("Test 2 - Comparable Strings",
                languages,
                new String[]{"CSharp", "Java", "Python", "Ruby"});

        // Test 3: Comparator with descending integers.
        Integer[] descending = {15, 5, 30, 10, 20};

        bubbleSort(descending, Comparator.reverseOrder());

        System.out.println("\nDescending integers: "
                + Arrays.toString(descending));

        checkTest("Test 3 - Comparator Descending",
                descending, new Integer[]{30, 20, 15, 10, 5});

        // Test 4: Comparator with string lengths.
        String[] names = {"Michael", "Ann", "Christopher", "James"};

        bubbleSort(names, Comparator.comparingInt(String::length));

        System.out.println("\nNames sorted by length: "
                + Arrays.toString(names));

        checkTest("Test 4 - Comparator String Length",
                names,
                new String[]{"Ann", "James", "Michael", "Christopher"});

        // Test 5: Empty array.
        Integer[] empty = {};
        bubbleSort(empty);
        checkTest("Test 5 - Empty Array",
                empty, new Integer[]{});

        // Test 6: Already sorted array.
        Integer[] sorted = {1, 2, 3, 4, 5};
        bubbleSort(sorted);
        checkTest("Test 6 - Already Sorted",
                sorted, new Integer[]{1, 2, 3, 4, 5});

        System.out.println("\nAll Tests: PASSED");
    }
}
