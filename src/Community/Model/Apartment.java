package Community.Model;

import java.util.ArrayList;
import java.util.List;

public class Apartment {

    private int number;
    private Owner owner;
    private List<Payment> payments;
    private List<ServiceRequest> serviceRequests;

    public Apartment(int number, Owner owner) {
        if (number <= 0 || owner == null) {
            throw new IllegalArgumentException();
        }
        this.number = number;
        this.owner = owner;
        this.payments = new ArrayList<>();
        this.serviceRequests = new ArrayList<>();
    }

    public int getNumber() {
        return number;
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    public void addServiceRequest(ServiceRequest request) {
        serviceRequests.add(request);
    }
}
