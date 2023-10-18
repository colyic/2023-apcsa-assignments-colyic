public class Employee {
    private String name;
    private int age;
    private int salary;

    public Employee() {

    }

    public Employee(int age, String name, int salary) {
        this.age = age;
        this.name = name;
        this.salary = salary;
    }

    public Employee(int age) {
        this.age = age;
    }

    // getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    public void printName() {
        System.out.println(name);
    }

    public void printDescription() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
    }

    public static void welcomeMsg() {
        System.out.println("Welcome");
    }
}
