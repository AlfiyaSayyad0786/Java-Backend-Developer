class Calculator {

    void add(int a, int b) {
        int result = a + b;
        System.out.println("Addition: " + result);
    }
}

public class MethodWithParameterss {
    public static void main(String[] args) {

        Calculator c1 = new Calculator();

        c1.add(10, 20);
        c1.add(50, 30);
    }
}