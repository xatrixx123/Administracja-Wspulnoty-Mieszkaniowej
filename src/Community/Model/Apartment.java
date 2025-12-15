package Community.Model;

import java.util.ArrayList;
import java.util.List;

public class Apartment {
    int id;
    String number;
    int floor;
    double area;
    Owner owner;
    List<Payment> payments = new ArrayList<>();
    List<ServiceRequest> serviceRequests = new ArrayList<>();

    public Apartment(int id, String number, int floor, double area, Owner owner) {
        this.id = id;
        this.number = number;
        this.floor = floor;
        this.area = area;
        this.owner = owner;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }

    public List<ServiceRequest> getServiceRequests() {
        return serviceRequests;
    }

    public void setServiceRequests(List<ServiceRequest> serviceRequests) {
        this.serviceRequests = serviceRequests;
    }
}