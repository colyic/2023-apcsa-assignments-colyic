public class Strings {
    public static void main(String[] args) {
        printString("word");
        backwardString("word");
        System.out.println(countChar("wordword", 'w'));
    }

    public static void printString(String str) {
        if (str.length() == 0) {
            return;
        } else {
            System.out.print(str.substring(0, 1));
            printString(str.substring(1));
        }
    }

    public static void backwardString(String str) {
        if (str.length() == 0) {
            return;
        } else {
            System.out.print(str.substring(str.length() - 1));
            backwardString(str.substring(0, str.length() - 1));
        }
    }

    public static int countChar(String word, char ch) {
        if (word.length() == 0) {
            return 0;
        } else if (word.charAt(0) == ch) {
            return 1 + countChar(word.substring(1), ch);
        } else {
            return 0 + countChar(word.substring(1), ch);
        }
    }
}
