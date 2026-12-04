package day3;

import java.io.*;
import java.util.*;

public class day3 {

    public static boolean isSquare(char grid[][], int i, int j, int dim) {
        if (grid[i][j] == '#' &&
                grid[i][j + dim] == '#' &&
                grid[i + dim][j] == '#' &&
                grid[i + dim][j + dim] == '#') {
            return true;
        } else
            return false;
    }

    public static long partOne(char[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;
        long count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                int size = Math.min(rows - i - 1, cols - j - 1);

                for (int dim = 1; dim <= size; dim++) {

                    if (grid[i][j] == '#' &&
                            grid[i][j + dim] == '#' &&
                            grid[i + dim][j] == '#' &&
                            grid[i + dim][j + dim] == '#') {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    public static long partTwo(char[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;
        long count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                int size = Math.min(rows - i - 1, cols - j - 1);

                for (int dim = 1; dim <= size; dim++) {
                    for (int d = dim; j - d == j; d--) {

                        if ((grid[i][j] == '#' &&
                                grid[i + dim][j - d] == '#' &&
                                grid[i + 2 * dim][j+j%d] == '#' &&
                                grid[i + dim][j+dim+j%d] == '#') || isSquare(grid, i, j, dim)) {
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args) throws IOException {

        List<String> lines = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File("input.txt"))) {
            while (scanner.hasNextLine()) {
                lines.add(scanner.nextLine().trim());
            }
        }

        char[][] grid = new char[lines.size()][];

        for (int i = 0; i < lines.size(); i++) {
            grid[i] = lines.get(i).toCharArray();
        }

        System.out.println("Result: " + partOne(grid));
    }
}