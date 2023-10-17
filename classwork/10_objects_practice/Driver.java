public class Driver {
    public static void main(String[] args) {
        Employee employee1 = new Employee(30, "Bob", 52000);
        System.out.println(employee1.getName());
        employee1.setName("Bobby");
        System.out.println(employee1.getName());
        Employee.print();

        Employee employee2 = new Employee(55);
        System.out.println(employee2.getAge());
    }
}
