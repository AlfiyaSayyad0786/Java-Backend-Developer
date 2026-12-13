
class Bank {
    void getInterestRate() {
        System.out.println("Bank interest rate");
    }
}

class SBI extends Bank {
    @Override
    void getInterestRate() {
        System.out.println("SBI interest rate is 7%");
    }
}

class HDFC extends Bank {
    @Override
    void getInterestRate() {
        System.out.println("HDFC interest rate is 8%");
    }
}

public class BankOverriding {
    public static void main(String[] args) {
        SBI obj1 = new SBI();
        obj1.getInterestRate();

        HDFC obj2 = new HDFC();
        obj2.getInterestRate();
    }
}
