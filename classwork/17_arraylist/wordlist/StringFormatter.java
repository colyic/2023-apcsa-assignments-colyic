import java.util.ArrayList;

public class StringFormatter {
    public static int totalLetters(ArrayList<String> wordList) {
        int total = 0;

        for (String str : wordList) {
            total += str.length();
        }
        return total;
    }

    public static int basicGapWidth(ArrayList<String> wordList, int formattedLen) {
        return (formattedLen - totalLetters(wordList)) / (wordList.size() - 1);
    }

    public static int leftoverSpaces(ArrayList<String> wordList, int formattedLen) {
        return (formattedLen - totalLetters(wordList)) % (wordList.size() - 1);
    }
}
