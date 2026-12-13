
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

public class ShapeOverriding {
    public static void main(String[] args) {
        Circle obj = new Circle();
        obj.draw();
    }
}
