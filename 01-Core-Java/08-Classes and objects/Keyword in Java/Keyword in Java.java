class Student {
    int age = 19;

    void display() {
        System.out.println(this.age);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}