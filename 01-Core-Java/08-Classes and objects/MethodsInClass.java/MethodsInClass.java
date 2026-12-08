class Calculator {

    void add() {
        int a = 10;
        int b = 20;

        int result = a + b;

        System.out.println("Addition: " + result);
    }

    void subtract() {
        int a = 20;
        int b = 10;

        int result = a - b;

        System.out.println("Subtraction: " + result);
    }
}

public class MethodsInClass {
    public static void main(String[] args) {

        Calculator c1 = new Calculator();

        c1.add();
        c1.subtract();
    }
}