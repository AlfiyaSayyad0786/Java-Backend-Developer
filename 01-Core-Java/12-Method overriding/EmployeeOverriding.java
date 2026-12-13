class Employee {
    void work() {
        System.out.println("Employee is work");
    }
}
class Manager extends Employee {
    @Override
    void work() {
        System.out.println("Manager is managing team");
    }
}
public class EmployeeOverriding {
    public static void main(String[] args) {
        Manager obj = new Manager();
        obj.work();
    }
}
