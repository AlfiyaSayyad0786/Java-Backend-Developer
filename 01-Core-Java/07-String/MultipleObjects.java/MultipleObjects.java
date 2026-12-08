class Student {

    String name;
    int age;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class MultipleObjects {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Alfiya";
        s1.age = 19;

        Student s2 = new Student();
        s2.name = "Sara";
        s2.age = 20;

        s1.display();
        s2.display();
    }
}
