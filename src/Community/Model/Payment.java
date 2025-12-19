package Community.Model;

import Community.Enums.PaymentType;

public class Payment {

    private double amount;
    private PaymentType paymentType;

    public Payment(double amount, PaymentType paymentType) {
        if (amount <= 0 || paymentType == null) {
            throw new IllegalArgumentException();
        }
        this.amount = amount;
        this.paymentType = paymentType;
    }

    public Payment(PaymentType paymentType) {
        this(100.0, paymentType);
    }
}
