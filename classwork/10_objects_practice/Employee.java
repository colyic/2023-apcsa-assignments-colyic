public class Employee {
    private String name;
    private int age;
    private int salary;

    public Employee() {

    }

    public Employee(int myAge, String myName, int mySalary) {
        age = myAge;
        name = myName;
        salary = mySalary;
    }

    public Employee(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String myName) {
        name = myName;
    }

    public static void print() {
        System.out.println("hello");
    }
}
