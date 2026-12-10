class  parent {
    void showParent() {
        System.out.println("This is parent class");
    }
}
class child extends parent {
    void showChild() {
        System.out.println("This is child class");
    }
}
public class BasicInheritance {
    public static void main(String[] args) {
        child obj = new child();
        obj.showParent();
        obj.showChild();
    }
}