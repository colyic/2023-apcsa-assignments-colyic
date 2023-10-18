public class Driver {
    public static void main(String[] args) {
        Employee employee1 = new Employee(30, "Bob", 52000);
        System.out.println(employee1.getName());
        employee1.setName("Bobby");
        System.out.println(employee1.getName());
        Employee.welcomeMsg();

        Employee employee2 = new Employee(55);
        System.out.println(employee2.getAge());

        Employee employee3 = new Employee(21, "Joe", 70000);
        employee3.printDescription();

        // Yes, you can call static methods from non-static ones.
        // test2();
        // You cannot call a non-static method from a static one unless you are calling it on an instance.
    }

    public static void test1() {
        System.out.println("test1");
    }

    public void test2() {
        System.out.println("test2");
        test1();
    }
}
