public class Driver {
    public static void main(String[] args) {
        // NoNullArrayList
        NoNullArrayList<Integer> arr1 = new NoNullArrayList<>();

        arr1.add(5);
        arr1.add(2);
        arr1.add(0, 2);

        System.out.println(arr1);

        // OrderedArrayList
        OrderedArrayList<Integer> arr2 = new OrderedArrayList<>();

        arr2.add(2);
        arr2.add(55);
        arr2.add(10);
        arr2.add(1);
        arr2.add(34);
        arr2.set(2, 11);
        arr2.add(5, 2351125);

        System.out.println(arr2);
    }
}
