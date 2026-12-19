/*
 * Author: Peter Ddamulira
 * Course: CSD420 - Advanced Java Programming
 * Original Assignment: Module 2.2 - Binary File I/O
 * Revised Assignment: Module 11.3 - Review
 * Revision Date: December 18, 2026
 *
 * Purpose:
 * Read and display previously generated integers and doubles
 * stored in a binary data file.
 *
 * Revision:
 * Added descriptive documentation based on instructor feedback.
 * Original programming logic remains unchanged.
 */

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;

/**
 * Reads numeric records from the binary data file created by
 * DdamuliraWriteData and displays each batch in the console.
 */
public class DdamuliraReadData {

    /**
     * Reads and displays all available batches of binary data.
     *
     * @param args command-line arguments, which are not required
     */
    public static void main(String[] args) {

        // Use the same binary filename as the writing program.
        String fileName = "Ddamulira datafile.dat";

        // Open the file for binary input. DataInputStream reads
        // primitive values in their original binary representation.
        // Try-with-resources automatically closes the input stream.
        try (DataInputStream input = new DataInputStream(
                new FileInputStream(fileName))) {

            // Number each batch so appended records are distinguishable.
            int batch = 1;

            // Continue reading while bytes remain in the file.
            while (input.available() > 0) {

                System.out.println("\nData Set " + batch);
                System.out.println("Integers:");

                // Read five integers in the same order used when writing.
                for (int i = 0; i < 5; i++) {
                    System.out.println(input.readInt());
                }

                System.out.println("Doubles:");

                // Read five double values and display each value
                // rounded to two decimal places for readability.
                for (int i = 0; i < 5; i++) {
                    System.out.printf("%.2f%n", input.readDouble());
                }

                // Advance the batch counter before reading more records.
                batch++;
            }

        } catch (EOFException e) {

            // Handle an end-of-file condition encountered during reading.
            System.out.println("\nFinished reading the data file.");

        } catch (IOException e) {

            // Report other file access or reading errors to the console.
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
