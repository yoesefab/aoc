import java.io.*;
import java.util.*;

public class day2 {

    public static long partOne(String program) {

        int currentPosition = 0;
        long totalDistance = 0;
        String colors = "roygbv";
        int i = 0;

        while (i < program.length()) {

            currentPosition = (currentPosition + 1) % colors.length();
            totalDistance++;

            if (program.charAt(i) == colors.charAt(currentPosition)) {
                i++;
            }
        }

        return totalDistance;
    }

    public static long partTwo(String program) {

    String colors = "roygbv";
    Map<Character, Integer> frequencies = new HashMap<>();

    int currentPosition = 0;
    long totalDistance = 0;

    // 1. Count the frequency of each color
    for (char color : program.toCharArray()) {
        if (frequencies.containsKey(color)) {
            frequencies.put(color, frequencies.get(color) + 1);
        } else {
            frequencies.put(color, 1);
        }
    }

    while (!frequencies.isEmpty()) {

        int maxDistance = 0;
        char selectedColor = ' ';

        // 2. Find the color with the greatest distance
        for (char color : frequencies.keySet()) {

            int targetPosition = colors.indexOf(color);

            int distance = (targetPosition - currentPosition + 6) % 6;

            if (distance == 0) {
                distance = 6;
            }

            if (distance > maxDistance) {
                maxDistance = distance;
                selectedColor = color;
            }
        }

        // 3. Update distance and position
        totalDistance += maxDistance;
        currentPosition = colors.indexOf(selectedColor);

        // 4. Consume the selected instruction
        frequencies.put(selectedColor, frequencies.get(selectedColor) - 1);

        // 5. Remove the color if no occurrences remain
        if (frequencies.get(selectedColor) == 0) {
            frequencies.remove(selectedColor);
        }
    }

    return totalDistance;
}



    public static void main(String[] args) throws IOException {

        String program;

        try (Scanner scanner = new Scanner(new File("input.txt"))) {
            program = scanner.nextLine().trim();
        }

        System.out.println("Result: " + partTwo(program));
    }
}