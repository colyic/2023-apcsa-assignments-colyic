public class SnapShot {
    public static void main(String[] args) {
        String[] array = {"Welcome", "to", "the snap shot", "app!"};

        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }

        array[0] = "Upgrade";
        array[3] = "premium app";

        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
}
