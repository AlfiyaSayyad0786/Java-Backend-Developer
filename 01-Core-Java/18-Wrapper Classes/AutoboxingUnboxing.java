public class AutoboxingUnboxing {
    public static void main(String[] args) {
        int a = 100;
        Integer obj = a;
        int b = obj;
        System.out.println("Wrapper: " + obj);
        System.out.println("Primitive: " + b);
        }
    
}
