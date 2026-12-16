class Employee {

    void work() {
        System.out.println("Employee is working");
    }

    void department() {
        System.out.println("General Department");
    }
}

class Developer extends Employee {

    @Override
    void work() {
        System.out.println("Developer writes Java code");
    }

    @Override
    void department() {
        System.out.println("Software Development");
    }
}

class Manager extends Employee {

    @Override
    void work() {
        System.out.println("Manager manages the team");
    }

    @Override
    void department() {
        System.out.println("Management Department");
    }
}

public class EmployeeRuntime {
    public static void main(String[] args) {

        Employee obj;

        obj = new Developer();
        obj.work();
        obj.department();

        System.out.println("----------------");

        obj = new Manager();
        obj.work();
        obj.department();
    }
}