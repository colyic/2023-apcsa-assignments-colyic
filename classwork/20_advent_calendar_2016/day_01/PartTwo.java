import java.util.ArrayList;
import java.util.Arrays;

public class PartTwo {
    public static void main(String[] args) {
        String input = "L3, R1, L4, L1, L2, R4, L3, L3, R2, R3, L5, R1, R3, L4, L1, L2, R2, R1, L4, L4, R2, L5, R3, R2, R1, L1, L2, R2, R2, L1, L1, R2, R1, L3, L5, R4, L3, R3, R3, L5, L190, L4, R4, R51, L4, R5, R5, R2, L1, L3, R1, R4, L3, R1, R3, L5, L4, R2, R5, R2, L1, L5, L1, L1, R78, L3, R2, L3, R5, L2, R2, R4, L1, L4, R1, R185, R3, L4, L1, L1, L3, R4, L4, L1, R5, L5, L1, R5, L1, R2, L5, L2, R4, R3, L2, R3, R1, L3, L5, L4, R3, L2, L4, L5, L4, R1, L1, R5, L2, R4, R2, R3, L1, L1, L4, L3, R4, L3, L5, R2, L5, L1, L1, R2, R3, L5, L3, L2, L1, L4, R4, R4, L2, R3, R1, L2, R1, L2, L2, R3, R3, L1, R4, L5, L3, R4, R4, R1, L2, L5, L3, R1, R4, L2, R5, R4, R2, L5, L3, R4, R1, L1, R5, L3, R1, R5, L2, R1, L5, L2, R2, L2, L3, R3, R3, R1";
        String[] arrInput = input.split(", ");

        int x = 0;
        int y = 0;

        int[] arr = {x, y};
        ArrayList<int[]> pastLocations = new ArrayList<>();

        int orientation = 0;

        for(int i = 0; i < arrInput.length; i++) {
            if (arrInput[i].charAt(0) == 'L') {
                if (orientation == 0) {
                    orientation = 270;
                } else {
                    orientation -= 90;
                }
            } else {
                if (orientation == 270) {
                    orientation = 0;
                } else {
                    orientation += 90;
                }
            }

            if (orientation == 0) {
                for (int j = 0; j < Integer.valueOf(arrInput[i].substring(1)); j++) {
                    y++;
                    pastLocations.add(new int[] {x, y});
                }
            } else if (orientation == 90) {
                for (int j = 0; j < Integer.valueOf(arrInput[i].substring(1)); j++) {
                    x++;
                    pastLocations.add(new int[] {x, y});
                }
            } else if (orientation == 180) {
                for (int j = 0; j < Integer.valueOf(arrInput[i].substring(1)); j++) {
                    y--;
                    pastLocations.add(new int[] {x, y});
                }
            } else if (orientation == 270) {
                for (int j = 0; j < Integer.valueOf(arrInput[i].substring(1)); j++) {
                    x--;
                    pastLocations.add(new int[] {x, y});
                }
            }
        }

        for (int i = 0; i < pastLocations.size(); i++) {
            for (int j = i + 1; j < pastLocations.size(); j++) {
                if (Arrays.equals(pastLocations.get(i), pastLocations.get(j))) {
                    System.out.println(pastLocations.get(i)[0] + pastLocations.get(i)[1]);
                    break;
                }
            }
        }
    }
}
