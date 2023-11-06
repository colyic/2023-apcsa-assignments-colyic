import java.util.ArrayList;

public class WordPairsList {
	/** The list of word pairs, initialized by the constructor. */
	private ArrayList<WordPair> allPairs;
	
	
	/** Constructs a WordPairList object as described in part (a).
	* Precondition: words.length >= 2
	*/
	public WordPairsList(String[] words){ /* to be implemented part (a) */ 
		allPairs = new ArrayList<WordPair>();

		for (int i = 0; i < words.length - 1; i++) {
			for (int j = i + 1; j < words.length; j++) {
				WordPair newWordPair = new WordPair(words[i], words[j]);
				allPairs.add(newWordPair);
			}
		}
	}
	
	/** Returns the number of matches as described in part (b).
	*/
	public int numMatches(){ /* to be implemented part (b) */ 
		int counter = 0;

		for (int i = 0; i < allPairs.size(); i++) {
			if (allPairs.get(i).getFirst().equals(allPairs.get(i).getSecond())) {
				counter++;
			}
		}
		return counter;
	}

	public String toString() {
		String str = "[";

		for (int i = 0; i < allPairs.size(); i++) {
			str = str + "[" + allPairs.get(i).getFirst() + ", " + allPairs.get(i).getSecond() + "]";
			
			if (i != allPairs.size() - 1) {
				str += ", ";
			}
		}
		str += "]";

		return str;
	}
}