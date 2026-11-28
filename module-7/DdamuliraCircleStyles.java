
/*
 * Student: Peter Ddamulira
 * Course: CSD420 - Advanced Java Programming
 * Assignment: Module 7.2 - JavaFX CSS Styling
 * Date: November 28, 2026
 *
 * Purpose:
 * Display four circles using an external CSS stylesheet.
 * Demonstrate JavaFX style classes and CSS IDs.
 * Include automated tests to verify the applied styles.
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.util.Objects;

public class DdamuliraCircleStyles extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Create four circles with equal radii.
        Circle circle1 = new Circle(25);
        Circle circle2 = new Circle(25);
        Circle circle3 = new Circle(25);
        Circle circle4 = new Circle(25);

        // Apply CSS style classes to the first two circles.
        circle1.getStyleClass().add("plaincircle");
        circle2.getStyleClass().add("plaincircle");

        // Apply CSS IDs to the red and green circles.
        circle3.setId("redcircle");
        circle4.setId("greencircle");

        // Create a bordered container for the first circle.
        StackPane borderedPane = new StackPane(circle1);
        borderedPane.getStyleClass().add("circleborder");
        borderedPane.setPrefSize(58, 200);

        // Arrange all four circles horizontally.
        HBox root = new HBox(5);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(5, 10, 5, 10));

        root.getChildren().addAll(
                borderedPane,
                circle2,
                circle3,
                circle4
        );

        // Create the scene and load the external stylesheet.
        Scene scene = new Scene(root, 245, 210);

        scene.getStylesheets().add(
                Objects.requireNonNull(
                        getClass().getResource("mystyle.css")
                ).toExternalForm()
        );

        // Configure and display the application window.
        primaryStage.setTitle("Exercise31_01");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();

        // Ensure CSS has been applied before testing.
        root.applyCss();
        root.layout();

        // Execute automated tests.
        runTests(
                circle1,
                circle2,
                circle3,
                circle4,
                borderedPane,
                scene,
                root
        );
    }

    // Verify a condition and report the test result.
    private void checkTest(String testName, boolean condition) {

        if (!condition) {
            throw new AssertionError(testName + ": FAILED");
        }

        System.out.println(testName + ": PASSED");
    }

    // Test circle colors, borders, stylesheet, and layout.
    private void runTests(
            Circle circle1,
            Circle circle2,
            Circle circle3,
            Circle circle4,
            StackPane borderedPane,
            Scene scene,
            HBox root) {

        System.out.println("CSD420 - Module 7.2");
        System.out.println("JavaFX CSS Styling Tests");
        System.out.println("--------------------------------");

        // Test 1: First circle has white fill.
        checkTest(
                "Test 1 - First Circle White Fill",
                Color.WHITE.equals(circle1.getFill())
        );

        // Test 2: First circle has black stroke.
        checkTest(
                "Test 2 - First Circle Black Stroke",
                Color.BLACK.equals(circle1.getStroke())
        );

        // Test 3: Second circle has white fill.
        checkTest(
                "Test 3 - Second Circle White Fill",
                Color.WHITE.equals(circle2.getFill())
        );

        // Test 4: Second circle has black stroke.
        checkTest(
                "Test 4 - Second Circle Black Stroke",
                Color.BLACK.equals(circle2.getStroke())
        );

        // Test 5: Third circle has red fill.
        checkTest(
                "Test 5 - Red Circle",
                Color.RED.equals(circle3.getFill())
        );

        // Test 6: Fourth circle has green fill.
        checkTest(
                "Test 6 - Green Circle",
                Color.GREEN.equals(circle4.getFill())
        );

        // Test 7: First circle container has a black border.
        checkTest(
                "Test 7 - Black Rectangle Border",
                borderedPane.getBorder() != null
                && !borderedPane.getBorder().getStrokes().isEmpty()
                && Color.BLACK.equals(
                    borderedPane.getBorder()
                        .getStrokes().get(0).getTopStroke()
                )
        );

        // Test 8: External CSS stylesheet is loaded.
        checkTest(
                "Test 8 - External CSS Loaded",
                scene.getStylesheets().stream()
                        .anyMatch(path -> path.endsWith("mystyle.css"))
        );

        // Test 9: All four circles have the same radius.
        checkTest(
                "Test 9 - Equal Circle Sizes",
                circle1.getRadius() == 25
                && circle2.getRadius() == 25
                && circle3.getRadius() == 25
                && circle4.getRadius() == 25
        );

        // Test 10: All four display elements are present.
        checkTest(
                "Test 10 - Four Display Elements",
                root.getChildren().size() == 4
                && borderedPane.getChildren().contains(circle1)
                && root.getChildren().contains(circle2)
                && root.getChildren().contains(circle3)
                && root.getChildren().contains(circle4)
        );

        System.out.println("--------------------------------");
        System.out.println("All Tests: PASSED");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
