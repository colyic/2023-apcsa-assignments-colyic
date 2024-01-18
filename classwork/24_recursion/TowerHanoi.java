public class TowerHanoi {
    public static void main(String[] args) {
        hanoiMedium(3, 'A', 'C', 'B');
    }

    public static void hanoiMild(int n, char source_rod, char destination_rod, char aux_rod) {
        if (n == 1) {
            System.out.println("Move ring " + n + " from source " + source_rod + " to destination " + destination_rod);
        } else {
            hanoiMild(n - 1, source_rod, aux_rod, destination_rod);
            System.out.println("Move ring " + n + " from source " + source_rod + " to destination " + destination_rod);
            hanoiMild(n - 1, aux_rod, destination_rod, source_rod);  
        }
    }

    public static void hanoiMedium(int n, char source_rod, char destination_rod, char aux_rod) {
        int count = 0;

        if (n == 1) {
            System.out.println("Move ring " + n + " from source " + source_rod + " to destination " + destination_rod);
            count++;
            System.out.println("Total number of moves: " + count);
        } else {
            hanoiMild(n - 1, source_rod, aux_rod, destination_rod);
            System.out.println("Move ring " + n + " from source " + source_rod + " to destination " + destination_rod);
            count++;
            hanoiMild(n - 1, aux_rod, destination_rod, source_rod);  
        }
    }
}
