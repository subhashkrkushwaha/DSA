package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class Sudoku {

    public static boolean isSafe(List<List<String>> sud, int row, int col, char dig) {
        String val = String.valueOf(dig);
        // Check row
        for (int i = 0; i < 9; i++) {
            if (sud.get(row).get(i).equals(val)) {
                return false;
            }
        }
        // Check column
        for (int i = 0; i < 9; i++) {
            if (sud.get(i).get(col).equals(val)) {
                return false;
            }
        }
        // Check 3x3 sub grid
        int sr = (row / 3) * 3;
        int sc = (col / 3) * 3;
        for (int i = sr; i < sr + 3; i++) {
            for (int j = sc; j < sc + 3; j++) {
                if (sud.get(i).get(j).equals(val)) {
                    return false;
                }
            }
        }

        return true;
    }
    public static boolean sudoku(List<List<String>> sud, int row, int col) {
        // Base case: if we reached end of grid
        if (row == 9) {
            printSudoku(sud);
            return true;
        }
        // Move to next cell || next line
        int nextRow = row;
        int nextCol = col + 1;
        if (nextCol == 9) {
            nextRow = row + 1;
            nextCol = 0;
        }
        // If cell already filled, skip
        if (!sud.get(row).get(col).equals(".")) {
            return sudoku(sud, nextRow, nextCol);
        }
        // Try placing digits 1–9
        for (char dig = '1'; dig <= '9'; dig++) {
            if (isSafe(sud, row, col, dig)) {
                sud.get(row).set(col, String.valueOf(dig));
                if (sudoku(sud, nextRow, nextCol)) {
                    return true;
                }
                sud.get(row).set(col, "."); // backtrack
            }
        }
        return false;
    }
    public static void printSudoku(List<List<String>> sud) {
        for (List<String> row : sud) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n = 9;
        List<List<String>> sud = new ArrayList<>();
        // Example: empty Sudoku (all '.')
        for (int i = 0; i < n; i++) {
            List<String> row = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                row.add(".");
            }
            sud.add(row);
        }
        sudoku(sud, 0, 0);
    }
}
