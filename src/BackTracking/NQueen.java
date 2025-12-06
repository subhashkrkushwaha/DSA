package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class NQueen {
    public static boolean isSafe(List<List<String>> board, int row, int col, int n) {
        // Check row Horizontal
        for (int i = 0; i < n; i++) {
            if (board.get(row).get(i).equals("Q")) return false;
        }
        // Check column vertical
        for (int i = 0; i < row; i++) {
            if (board.get(i).get(col).equals("Q")) return false;
        }
        // Check upper left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board.get(i).get(j).equals("Q")) return false;
        }
        // Check upper right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board.get(i).get(j).equals("Q")) return false;
        }
        return true;
    }
    public static void solve(List<List<String>> board, int row, int n) {
        if (row == n) {
            printBoard(board);
            System.out.println();
            return;
        }
        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col, n)) {
                board.get(row).set(col, "Q");
                solve(board, row + 1, n);
                board.get(row).set(col, "."); // backtrack
            }
        }
    }

    public static void printBoard(List<List<String>> board) {
        for (List<String> row : board) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n = 4;
        List<List<String>> board = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            List<String> row = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                row.add("."); // initialize all cells
            }
            board.add(row);
        }

        solve(board, 0, n);
    }
}
