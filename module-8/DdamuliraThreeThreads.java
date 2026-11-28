
/*
 * Student: Peter Ddamulira
 * Course: CSD420 - Advanced Java Programming
 * Assignment: Module 8.2 - Three Threads
 * Date: November 28, 2026
 *
 * Purpose:
 * Demonstrate Java multithreading using three concurrent
 * threads that generate random letters, digits, and special
 * characters and display them in a JavaFX TextArea.
 *
 * Each thread generates 10,000 characters for a total
 * of 30,000 characters.
 *
 * Platform.runLater() ensures that the JavaFX user
 * interface is updated safely from background threads.
 */

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;

public class DdamuliraThreeThreads extends Application {

    private static final int CHARACTER_COUNT = 10000;

    private static final String LETTERS =
            "abcdefghijklmnopqrstuvwxyz";

    private static final String DIGITS =
            "0123456789";

    private static final String SPECIAL_CHARACTERS =
            "!@#$%&*^";

    private TextArea textArea;
    private Label statusLabel;

    @Override
    public void start(Stage primaryStage) {

        // Create the text area for displaying characters.
        textArea = new TextArea();
        textArea.setEditable(false);
        textArea.setWrapText(true);
        textArea.setPrefRowCount(25);

        // Create the application heading.
        Label titleLabel = new Label(
                "Module 8.2 - Java Multithreading"
        );

        titleLabel.setStyle(
                "-fx-font-size: 20px; -fx-font-weight: bold;"
        );

        statusLabel = new Label(
                "Generating 30,000 random characters..."
        );

        // Create the application layout.
        VBox root = new VBox(
                10, titleLabel, statusLabel, textArea
        );

        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 850, 550);

        primaryStage.setTitle("DdamuliraThreeThreads");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Start the three concurrent threads.
        startThreads();
    }

    // Generate and display random characters individually.
    private void generateCharacters(
            String characters,
            CountDownLatch startSignal) {

        try {
            // Wait until all threads are ready to start.
            startSignal.await();

            ThreadLocalRandom random =
                    ThreadLocalRandom.current();

            for (int i = 0; i < CHARACTER_COUNT; i++) {

                char character = characters.charAt(
                        random.nextInt(characters.length())
                );

                // Display each character as it is generated.
                Platform.runLater(() ->
                        textArea.appendText(
                                String.valueOf(character)
                        )
                );

                // Encourage interleaving between threads.
                if (i % 10 == 0) {
                    Thread.sleep(1);
                }
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Create and execute three independent worker threads.
    private void startThreads() {

        CountDownLatch startSignal = new CountDownLatch(1);

        // Thread 1: Generate random letters.
        Thread letterThread = new Thread(
                () -> generateCharacters(
                        LETTERS, startSignal
                ),
                "Letter Thread"
        );

        // Thread 2: Generate random digits.
        Thread digitThread = new Thread(
                () -> generateCharacters(
                        DIGITS, startSignal
                ),
                "Digit Thread"
        );

        // Thread 3: Generate random special characters.
        Thread specialThread = new Thread(
                () -> generateCharacters(
                        SPECIAL_CHARACTERS, startSignal
                ),
                "Special Character Thread"
        );

        letterThread.setDaemon(true);
        digitThread.setDaemon(true);
        specialThread.setDaemon(true);

        // Start all three threads.
        letterThread.start();
        digitThread.start();
        specialThread.start();

        // Release the threads to begin generating characters.
        startSignal.countDown();

        // Wait for completion without blocking JavaFX.
        Thread completionThread = new Thread(() -> {

            try {
                letterThread.join();
                digitThread.join();
                specialThread.join();

                // Run tests after all characters are displayed.
                Platform.runLater(this::runTests);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }, "Completion Thread");

        completionThread.setDaemon(true);
        completionThread.start();
    }

    // Verify the generated characters and their quantities.
    private void runTests() {

        String output = textArea.getText();

        int letterCount = 0;
        int digitCount = 0;
        int specialCount = 0;
        int invalidCount = 0;
        int transitions = 0;
        int previousType = -1;

        for (char character : output.toCharArray()) {

            int currentType;

            if (LETTERS.indexOf(character) >= 0) {
                letterCount++;
                currentType = 0;

            } else if (DIGITS.indexOf(character) >= 0) {
                digitCount++;
                currentType = 1;

            } else if (
                    SPECIAL_CHARACTERS.indexOf(character) >= 0
            ) {
                specialCount++;
                currentType = 2;

            } else {
                invalidCount++;
                currentType = 3;
            }

            // Count transitions between character categories.
            if (previousType != -1
                    && previousType != currentType) {
                transitions++;
            }

            previousType = currentType;
        }

        System.out.println("CSD420 - Module 8.2");
        System.out.println("Three Threads Testing");
        System.out.println("--------------------------------");

        System.out.println("Letters: " + letterCount);
        System.out.println("Digits: " + digitCount);
        System.out.println("Special Characters: " + specialCount);
        System.out.println("Total Characters: " + output.length());
        System.out.println("Category Transitions: " + transitions);

        System.out.println("--------------------------------");

        checkTest(
                "Test 1 - 10,000 Letters",
                letterCount == CHARACTER_COUNT
        );

        checkTest(
                "Test 2 - 10,000 Digits",
                digitCount == CHARACTER_COUNT
        );

        checkTest(
                "Test 3 - 10,000 Special Characters",
                specialCount == CHARACTER_COUNT
        );

        checkTest(
                "Test 4 - 30,000 Total Characters",
                output.length() == CHARACTER_COUNT * 3
        );

        checkTest(
                "Test 5 - No Invalid Characters",
                invalidCount == 0
        );

        checkTest(
                "Test 6 - Interleaved Character Output",
                transitions > 2
        );

        System.out.println("--------------------------------");
        System.out.println("All Tests: PASSED");

        statusLabel.setText(
                "Completed: 30,000 characters | "
                + "10,000 letters | "
                + "10,000 digits | "
                + "10,000 symbols | All Tests PASSED"
        );
    }

    // Report whether each test passed.
    private void checkTest(String name, boolean condition) {

        if (!condition) {
            statusLabel.setText("Testing failed: " + name);
            throw new AssertionError(name + ": FAILED");
        }

        System.out.println(name + ": PASSED");
    }

    // Launch the JavaFX application.
    public static void main(String[] args) {
        launch(args);
    }
}
