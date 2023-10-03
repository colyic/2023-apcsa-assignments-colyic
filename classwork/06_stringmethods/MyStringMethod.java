public class MyStringMethod {
    public static void main(String[] args) {
        System.out.println(myIndexOf("word", "or"));
        System.out.println("abcde".compareTo("abcdef"));
        System.out.println('a' > 'b');
    }

      // Explain how IndexOf method works in a few sentences
      // Returns the index of the first character of a substring inside of a string
      // Then implement your own myIndexOf
      public static int myIndexOf(String myString, String targetString){
        for (int i = 0; i < myString.length() - targetString.length(); i++) {
          if (myString.substring(i, i + targetString.length()).equals(targetString)) {
            return i;
          }
        }
        return -1;
      }                             
      
      // Explain how CompareTo method works in a few sentences
      // Compare the Unicode value of each character
      // Then implement your own myCompareTo
      public static int myCompareTo(String myString, String otherString){
        int sum = 0;

        return sum;
      }
    
      // Explain how parseInt method works in a few sentences
      // Converts a string to an integer
      // Then implement your own myParseInt()
      public static int myparseInt(String myString){
        r
      }
}
