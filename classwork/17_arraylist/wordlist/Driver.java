import java.util.ArrayList;

public class Driver {
    public static void main(String[] args) {
        ArrayList<String> newWordList = new ArrayList<String>();

        newWordList.add("GREEN");
        newWordList.add("EGGS");
        newWordList.add("AND");
        newWordList.add("HAM");

        System.out.println(StringFormatter.totalLetters(newWordList));
        System.out.println(StringFormatter.basicGapWidth(newWordList, 20));
        System.out.println(StringFormatter.leftoverSpaces(newWordList, 20));
    }
}
