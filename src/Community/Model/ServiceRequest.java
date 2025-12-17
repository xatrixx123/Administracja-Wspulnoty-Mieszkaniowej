package Community.Model;

import java.time.LocalDate;
import Community.Enums.RequestType;

public class ServiceRequest {

    int id;
    RequestType requestType;
    String description;
    Apartment apartment;
    LocalDate date;
    boolean resolved;

    public ServiceRequest(int id, RequestType requestType, String description, Apartment apartment) {
        this.id = id;
        this.requestType = requestType;
        this.description = description;
        this.apartment = apartment;
        this.date = LocalDate.now();
        this.resolved = false;
    }

    public void markAsResolved() {
        resolved = true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public RequestType getRequestType() {
        return requestType;
    }

    public void setRequestType(RequestType requestType) {
        this.requestType = requestType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Apartment getApartment() {
        return apartment;
    }

    public void setApartment(Apartment apartment) {
        this.apartment = apartment;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public boolean isResolved() {
        return resolved;
    }

    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }
}