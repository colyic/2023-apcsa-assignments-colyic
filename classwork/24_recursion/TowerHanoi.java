public class TowerHanoi {
    public static void main(String[] args) {
        hanoi(4, 'A', 'C', 'B');
    }

    public static void hanoi(int n, char source_rod, char destination_rod, char aux_rod) {
        if (n == 1) {
            System.out.println("Move ring from " + source_rod + " to " + destination_rod);
        } else {
            
        }
    }
}
