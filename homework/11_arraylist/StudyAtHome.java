import java.util.ArrayList;

public class StudyAtHome {
   public static void main(String[] args) {

    // Rewrite this code using an ArrayList instead of an array
    //    String[] toDoList = new String[3];
    //    toDoList[0] = "Review the lessons";
    //    toDoList[1] = "Drink water";
    //    toDoList[2] = "Work on the lab";

    ArrayList<String> toDoList = new ArrayList<String>();
    toDoList.add("Review the lessons"); 
    toDoList.add("Drink water");
    toDoList.add("Work on the lab");

    // changing element 1
    // toDoList[1] = "Do homework";
    toDoList.set(1, "Do homework");

    // System.out.println(toDoList.length + " things to do!");
    // System.out.println("Here's the first thing to do: "
    //     + toDoList[0] );

    System.out.println(toDoList.size() + " things to do!");
    System.out.println("Here's the first thing to do: " + toDoList.get(0));

    // remove item 0 and move everything down
    // (this can be done in 1 line with ArrayList)
    // toDoList[0] = toDoList[1];
    // toDoList[1] = toDoList[2];
    // toDoList[2] = "";
    toDoList.remove(0);

    // System.out.println("Here's the next thing to do: "
    //     + toDoList[0] );
    System.out.println("Here's the next thing to do: " + toDoList.get(0));

   }
}