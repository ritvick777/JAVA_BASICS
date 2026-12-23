
abstract class Payment {
    double amt;

    Payment(double amt) {
        this.amt = amt;
    }

    abstract void paying();
}

class CashOnDelivery extends Payment {

    CashOnDelivery(double amt) {
        super(amt);
    }

    @Override
    void paying() {
        System.out.println("CASH ON DELIVERY: " + amt);
    }
}

class UPI extends Payment {

    UPI(double amt) {
        super(amt);
    }

    @Override
    void paying() {
        System.out.println("UPI PAYMENT: " + amt);
    }
}

public class onlinepay {
    public static void main(String[] args) {

        Payment p = new CashOnDelivery(10000);
        Payment q = new UPI(4500);

        p.paying();
        q.paying();
    }
}
