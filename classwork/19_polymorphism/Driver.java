import java.util.ArrayList;

public class Driver {
    public static void main(String[] args) {
        Book historyTextbook = new TextBook("History", "Robert", 0, false);
        Book scienceTextbook = new TextBook("Science", "Mary", 0, false);
        Book fantasyNovel = new Novel("Yes", "Bob", 5, "Fantasy");
        Book romanceNovel = new Novel("No", "Bobby", 5, "Romance");

        ArrayList<Book> bookList = new ArrayList<>();
        bookList.add(historyTextbook);
        bookList.add(scienceTextbook);
        bookList.add(fantasyNovel);
        bookList.add(romanceNovel);
    }
}
