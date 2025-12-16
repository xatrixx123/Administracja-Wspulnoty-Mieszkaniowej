package Community.Model;

import java.util.ArrayList;
import java.util.List;

public class HousingCommunity {

    int id;
    String name;
    String address;
    List<Apartment> apartments = new ArrayList<>();

    public HousingCommunity(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public void addApartment(Apartment apartment) {
        apartments.add(apartment);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Apartment> getApartments() {
        return apartments;
    }

    public void setApartments(List<Apartment> apartments) {
        this.apartments = apartments;
    }
}