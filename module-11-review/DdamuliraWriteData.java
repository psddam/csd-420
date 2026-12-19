/*
 * Author: Peter Ddamulira
 * Course: CSD420 - Advanced Java Programming
 * Original Assignment: Module 2.2 - Binary File I/O
 * Revised Assignment: Module 11.3 - Review
 * Revision Date: December 18, 2026
 *
 * Purpose:
 * Generate five random integers and five random double values
 * and append them to a binary data file.
 *
 * Revision:
 * Added descriptive documentation based on instructor feedback.
 * Original programming logic remains unchanged.
 */

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Random;

/**
 * Generates random numeric values and stores them in a binary file.
 * Existing records are preserved when additional data is written.
 */
public class DdamuliraWriteData {

    /**
     * Generates and writes one batch of five integers and five doubles.
     *
     * @param args command-line arguments, which are not required
     */
    public static void main(String[] args) {

        // Specify the binary file and initialize the random generator.
        String fileName = "Ddamulira datafile.dat";
        Random random = new Random();

        // Allocate arrays for the five values of each numeric type.
        int[] integers = new int[5];
        double[] doubles = new double[5];

        // Generate integers from 1 through 100 and doubles from
        // 0.0 up to, but not including, 100.0.
        for (int i = 0; i < 5; i++) {
            integers[i] = random.nextInt(100) + 1;
            doubles[i] = random.nextDouble() * 100;
        }

        // Open the binary file in append mode. The true argument
        // preserves existing records instead of overwriting them.
        // Try-with-resources automatically closes the output stream.
        try (DataOutputStream output = new DataOutputStream(
                new FileOutputStream(fileName, true))) {

            // Write all five integers first, using four bytes per value.
            for (int number : integers) {
                output.writeInt(number);
            }

            // Write all five doubles next, using eight bytes per value.
            // The reading program must follow this same storage order.
            for (double number : doubles) {
                output.writeDouble(number);
            }

            // Confirm that the write operation completed successfully.
            System.out.println("Data saved to " + fileName);
            System.out.println("Five integers and five doubles added.");

        } catch (IOException e) {

            // Report file access or writing errors to the console.
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
