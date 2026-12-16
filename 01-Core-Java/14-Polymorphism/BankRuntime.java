class Bank {

    void getInterest() {
        System.out.println("General Bank Interest");
    }

    void displayBank() {
        System.out.println("Welcome to Bank");
    }
}

class SBI extends Bank {

    @Override
    void getInterest() {
        System.out.println("SBI Interest Rate");
    }

    @Override
    void displayBank() {
        System.out.println("Welcome to SBI Bank");
    }
}

class HDFC extends Bank {

    @Override
    void getInterest() {
        System.out.println("HDFC Interest Rate");
    }

    @Override
    void displayBank() {
        System.out.println("Welcome to HDFC Bank");
    }
}

public class BankRuntime {
    public static void main(String[] args) {

        Bank obj;

        obj = new SBI();
        obj.displayBank();
        obj.getInterest();

        System.out.println("----------------");

        obj = new HDFC();
        obj.displayBank();
        obj.getInterest();
    }
}