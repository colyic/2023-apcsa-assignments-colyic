public class MyArrays
{
    public static void main(String[] args)
    {
        /****** MAKE AN INT ARRAY WITH 10 ITEMS ******/
        
        // 1. Declare an int array with 10 default values
        int[] intArr = new int[10];

        // 2. Insert values (any) into the array at indices 0 to 8
        // Think: how can you insert the values without writting 9 lines of code
        for (int i = 0; i < intArr.length - 1; i++) {
            intArr[i] = i;
        }
        
        // 3. Set the value 1000 at index 2. Set the value -20 at index 3
        intArr[2] = 1000;
        intArr[3] = -20;
        
        // 4. Get the value at index 2 and print it out
        System.out.println(intArr[2]);
        
        // 5. Get the value at index 9 and print it out.
        System.out.println(intArr[9]);
        // What is that value? Why?
        // 0, because I didn't set the value
        
        // 6. What does it happen when you execute the next line?
        // System.out.println(intArr[10]);
        // Doesn't work because it's outside the array indices
        
        /****** MAKE A DOUBLE ARRAY WITH 10 ITEMS ******/
        // 1. Declare a double array with 10 default values
        double[] doubleArr = new double[10];
        
        // 2.Set any values at indices 0 and 9
        for (int i = 0; i < doubleArr.length; i++) {
            doubleArr[i] = i;
        }

        // 3. Get the value at index 0 and print it out. What is the value? Why?
        System.out.println(doubleArr[0]);
        // 0.0, because I set that as the value

        /******* MAKE A STRING ARRAY WITH 10 SLOTS  ******/
        // 1. Make an array with 10 initial value
        String[] strArr = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j"};
        
        // 2. Get and pring all the elements in your string array without writting 10 lines of code
        for (int i = 0; i < strArr.length; i++) {
            System.out.println(strArr[i]);
        }
      
        /******* MAKE A BOOLEAN ARRAY WITH 10 SLOTS  ******/
        // 1. Make a default boolean array with 10 values 
        boolean[] boolArr = new boolean[10];

        // 2. Set the any values at indices 5 and 0
        boolArr[0] = true;
        boolArr[5] = false;

        // 3. Get the values at indices 2, 9, 5 and 0 and print them out
        System.out.println(boolArr[2]);
        System.out.println(boolArr[9]);
        System.out.println(boolArr[5]);
        System.out.println(boolArr[0]);
    }
}