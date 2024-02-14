package classwork.NQueens;

public class NQueens {
    public static void main(String[] args) {

    }
    
    private boolean addQueen(int[][] arr, int r, int c) {
        if (arr[r][c] != -1) {
            arr[r][c] = -1;

            for (int i = 0; i < arr.length; i++) {
                for (int j = 0; j < arr[r].length; j++) {
                    if (i == r || j == c && arr[r][c] != -1) {
                        arr[r][c]++;
                    }
                }
            }
            return true;
        }
        return false;
    }
}