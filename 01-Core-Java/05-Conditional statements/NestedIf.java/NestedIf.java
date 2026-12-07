public class NestedIf {
    public static void main(String[] args) {

        int age = 20;
        boolean hasLicense = true;

        if (age >= 18) {
            if (hasLicense) {
                System.out.println("Eligible to drive");
            } else {
                System.out.println("License is required");
            }
        } else {
            System.out.println("Not eligible to drive");
        }
    }
}