class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a circle");
    }
}

public class ShapeExample {
    public static void main(String[] args) {

        Shape obj = new Circle();
        obj.draw();
    }
}