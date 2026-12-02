import java.io.*;
import java.util.*;

public class day1 {

    public static long partOne(List<Integer> ids) {
        Map<Integer, Integer> scores = new HashMap<>();

        // 1. Count the frequency of each ID.
        for (Integer id : ids) {
            if (scores.containsKey(id)) {
                scores.put(id, scores.get(id) + 1);
            } else {
                scores.put(id, 1);
            }
        }

        // 2. Find the three most frequent IDs.
        List<Map.Entry<Integer, Integer>> sorted = new ArrayList<>(scores.entrySet());

        sorted.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));


        // 3. Multiply those three IDs.
        int result = sorted.get(0).getKey() * sorted.get(1).getKey() * sorted.get(2).getKey();

        // 4. Return the result.

        return result;
    }

    public static long partTwo(List<Integer> ids) {
        Map<Integer, Integer> scores = new HashMap<>();

        // 1. Count the frequency of each ID.
        for (Integer id : ids) {
            if (scores.containsKey(id)) {
                scores.put(id, scores.get(id) + 1);
            } else {
                scores.put(id, 1);
            }
        }

        // 2. Find the three most frequent IDs.
        List<Map.Entry<Integer, Integer>> sorted = new ArrayList<>(scores.entrySet());

        sorted.sort(Map.Entry.comparingByValue());

        // 3. Multiply those three IDs.
        int result = sorted.get(0).getKey() * sorted.get(1).getKey() * sorted.get(2).getKey();

        // 4. Return the result.

        return result;
    }

    public static void main(String[] args) throws IOException {

        List<Integer> ids = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File("input.txt"))) {
            while (scanner.hasNextInt()) {
                ids.add(scanner.nextInt());
            }
        }

        System.out.println("Result: " + partOne(ids));
    }
}