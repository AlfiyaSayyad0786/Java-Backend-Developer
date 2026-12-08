
class Student {

    String name;
    int age;

    Student(String studentName, int studentAge) {
        name = studentName;
        age = studentAge;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class ParameterizedConstructor {

    public static void main(String[] args) {

        Student s1 = new Student("Alfiya", 19);

        s1.display();
    }
}
