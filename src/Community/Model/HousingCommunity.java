package Community.Model;

import java.util.ArrayList;
import java.util.List;

public class HousingCommunity {

    private List<Apartment> apartments;

    public HousingCommunity() {
        this.apartments = new ArrayList<>();
    }

    public void addApartment(Apartment apartment) {
        apartments.add(apartment);
    }

    public void removeApartment(int number) {
        apartments.removeIf(a -> a.getNumber() == number);
    }

    public Apartment findApartment(int number) {
        for (Apartment a : apartments) {
            if (a.getNumber() == number) {
                return a;
            }
        }
        return null;
    }
}
