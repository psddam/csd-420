
/*
 * Name: Peter Ddamulira
 * Course: CSD420 - Advanced Java Programming
 * Assignment: Module 11.2
 * Date: December 18, 2026
 *
 * Description: Demonstrates JSON serialization and
 * deserialization using Google Gson.
 *
 * Source: Adapted from the Gson User Guide,
 * Array Examples section.
 * https://google.github.io/gson/UserGuide.html#array-examples
 */

import com.google.gson.Gson;
import java.util.Arrays;

public class DdamuliraJsonExample {

    public static void main(String[] args) {

        Gson gson = new Gson();

        int[] numbers = {10, 20, 30, 40, 50};

        String[] teams = {
            "Manchester City",
            "Arsenal",
            "Liverpool"
        };

        // Convert Java arrays into JSON.
        String numbersJson = gson.toJson(numbers);
        String teamsJson = gson.toJson(teams);

        System.out.println("====================================");
        System.out.println("GOOGLE GSON - JSON DEMONSTRATION");
        System.out.println("Peter Ddamulira | Module 11.2");
        System.out.println("====================================");

        System.out.println("\nSerialization:");
        System.out.println("Numbers: " + numbersJson);
        System.out.println("Teams: " + teamsJson);

        // Convert JSON back into Java arrays.
        int[] restoredNumbers =
                gson.fromJson(numbersJson, int[].class);

        String[] restoredTeams =
                gson.fromJson(teamsJson, String[].class);

        System.out.println("\nDeserialization:");
        System.out.println(Arrays.toString(restoredNumbers));
        System.out.println(Arrays.toString(restoredTeams));

        // Verify the converted data matches the original.
        boolean passed =
                Arrays.equals(numbers, restoredNumbers)
                && Arrays.equals(teams, restoredTeams);

        System.out.println("\n====================================");
        System.out.println("TEST RESULT: "
                + (passed ? "PASS" : "FAIL"));
        System.out.println("====================================");
    }
}
