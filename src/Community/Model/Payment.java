package Community.Model;

import java.time.LocalDate;
import Community.Enums.PaymentType;

public class Payment {
    int id;
    double amount;
    PaymentType paymentType;
    LocalDate date;
    Apartment apartment;

    public Payment(int id, double amount, PaymentType paymentType, Apartment apartment) {
        this.id = id;
        this.amount = amount;
        this.paymentType = paymentType;
        this.apartment = apartment;
        this.date = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Apartment getApartment() {
        return apartment;
    }

    public void setApartment(Apartment apartment) {
        this.apartment = apartment;
    }
}
