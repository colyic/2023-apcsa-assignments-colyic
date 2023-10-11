import java.util.Arrays;

public class ChessBoard {
    public static void main(String[] args) {
        //Create an 8x8 2D String array called chess.
        String[][] chess = new String[8][8];

        // Add "-"
        for (int i = 0; i < chess.length; i++) {
            for (int j = 0; j < chess[i].length; j++) {
                if (i == 1 || i == 6) {
                    chess[i][j] = "Pawn";
                } else if (i == 0 || i == 7) {
                    if (j == 0 || j == 7) {
                        chess[i][j] = "Rook";
                    } else if (j == 1 || j == 6) {
                        chess[i][j] = "Knight";
                    } else if (j == 3) {
                        chess[i][j] = "Queen";
                    } else if (j == 4) {
                        chess[i][j] = "King";
                    } else {
                        chess[i][j] = "Bishop";
                    }
                } else {
                    chess[i][j] = "-";
                }
            }
        }
        
        //Use this method to print the chess board onto the console
        print(chess);
    }

    public static void print(String[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (j == array[i].length - 1) {
                    System.out.println(array[i][j]);
                } else {
                    System.out.print(array[i][j] + " ");
                }
            }
        }
    }
}
