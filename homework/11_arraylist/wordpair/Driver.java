import java.util.ArrayList;

public class Driver{
     public static void main(String[] args) {
        // WordPair wordpair = new WordPair("hi", "there");
        // ArrayList<WordPair> allPairs = new ArrayList<>();
        // allPairs.add(wordpair);

     	 // Array of strings
         String[] words = {"Hi", "there", "Tyler", "Sam", "Hi", "there"};
         
         // Create an ArrayList with words pairs
         WordPairsList list = new WordPairsList(words);
         
         // Print the list
         System.out.println(list);
         
         // Print number of matched pairs
         System.out.println("The number of matched pairs is: " + list.numMatches());
         
         // ADD MORE TEST CASES (at least 2 more)
         String[] words2 = {"hi", "hi", "hi", "yes"};
         WordPairsList list2 = new WordPairsList(words2);

         System.out.println(list2);
         System.out.println("The number of matched pairs is: " + list2.numMatches());

         String[] words3 = {"banana", "hi", "hi", "hi", "hello"};
         WordPairsList list3 = new WordPairsList(words3);

         System.out.println(list3);
         System.out.println("The number of matched pairs is: " + list3.numMatches());
     }
 }