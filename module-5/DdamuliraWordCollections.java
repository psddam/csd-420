
/*
 * Student: Peter Ddamulira
 * Course: CSD420 - Advanced Java Programming
 * Assignment: Module 5.2 - Java Collections
 * Date: November 14, 2026
 *
 * Purpose:
 * Read words from collection_of_words.txt,
 * remove duplicates, and display unique words
 * in ascending and descending alphabetical order.
 *
 * TreeSet automatically stores unique values
 * and maintains their natural sorted order.
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.TreeSet;

public class DdamuliraWordCollections {

    private static final String FILE_NAME =
            "collection_of_words.txt";

    // Read words from the text file into a TreeSet.
    public static TreeSet<String> readUniqueWords(String fileName)
            throws FileNotFoundException {

        TreeSet<String> words = new TreeSet<>();

        try (Scanner input = new Scanner(new File(fileName))) {

            while (input.hasNext()) {
                words.add(input.next());
            }
        }

        return words;
    }

    // Verify sorting and duplicate removal.
    public static void runTests(TreeSet<String> words) {

        if (words.isEmpty()) {
            throw new AssertionError(
                    "Test failed: No words were loaded.");
        }

        ArrayList<String> ascending =
                new ArrayList<>(words);

        ArrayList<String> descending =
                new ArrayList<>(words.descendingSet());

        // Check ascending order.
        ArrayList<String> expectedAscending =
                new ArrayList<>(ascending);

        Collections.sort(expectedAscending);

        if (!ascending.equals(expectedAscending)) {
            throw new AssertionError(
                    "Test failed: Ascending order is incorrect.");
        }

        // Check descending order.
        ArrayList<String> expectedDescending =
                new ArrayList<>(ascending);

        Collections.reverse(expectedDescending);

        if (!descending.equals(expectedDescending)) {
            throw new AssertionError(
                    "Test failed: Descending order is incorrect.");
        }

        // Verify no duplicate words exist.
        if (words.size() != ascending.size()) {
            throw new AssertionError(
                    "Test failed: Duplicate words found.");
        }

        // Check that known words from the file were loaded.
        if (!words.contains("Java") ||
                !words.contains("Python") ||
                !words.contains("Programming")) {

            throw new AssertionError(
                    "Test failed: Expected words are missing.");
        }

        System.out.println("\nAll Tests: PASSED");
    }

    public static void main(String[] args) {

        System.out.println("CSD420 - Module 5.2");
        System.out.println("Java Collections - Unique Word Sorting");

        try {

            TreeSet<String> words =
                    readUniqueWords(FILE_NAME);

            System.out.println("\nUnique Words: "
                    + words.size());

            System.out.println("\nAscending Order:");

            for (String word : words) {
                System.out.println(word);
            }

            System.out.println("\nDescending Order:");

            for (String word : words.descendingSet()) {
                System.out.println(word);
            }

            runTests(words);

        } catch (FileNotFoundException e) {

            System.out.println(
                    "Error: Could not find " + FILE_NAME);
        }
    }
}
