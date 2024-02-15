package classwork.NQueens;

import java.util.Arrays;

public class NQueens {
    public static void main(String[] args) {
        int[][] board = new int[4][4];
        addQueen(board, 0, 0);
        System.out.println(Arrays.deepToString(board));
        addQueen(board, 1, 2);
        System.out.println(Arrays.deepToString(board));
        removeQueen(board, 1, 2);

        System.out.println(toString(board));
    }
    
    private static boolean addQueen(int[][] arr, int r, int c) {
        if (arr[r][c] == 0) {
            for (int i = 0; i < arr.length; i++) {
                for (int j = 0; j < arr[0].length; j++) {
                    if (i == r || j == c || (Math.abs(r - i) == Math.abs(c - j))) {
                        arr[i][j]++;
                    }
                }
            }

            arr[r][c] = -1;
            return true;
        }
        return false;
    }

    private static void removeQueen(int[][] arr, int r, int c) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (i == r || j == c || (Math.abs(r - i) == Math.abs(c - j))) {
                    arr[i][j]--;
                }
            }
        }

        arr[r][c] = 0;
    }

    public static String toString(int[][] arr) {
        String total = "";

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] == -1) {
                    total += "Q";
                } else {
                    total += "_";
                }

                if (j == arr[0].length - 1) {
                    total += "\n";
                } else {
                    total += " ";
                }
            }
        }
        return total;
    }
}