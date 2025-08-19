/**
 * hello
 */
public class Employee {
    String name;
    int age;
    int salary;

    // this is constructor because it's name same as class name
    Employee(String name , int age , int salary){
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Amit Kumar", 24, 500000);
        System.out.println(emp.name);
        System.out.println(emp.age);
        System.out.println(emp.salary);
    }
}
