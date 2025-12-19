package Community.Model;

public class Owner extends Person {

    private static int counter = 1;
    private int id;

    public Owner(String firstName, String lastName) {
        super(firstName, lastName);
        this.id = counter++;
    }

    public int getId() {
        return id;
    }

    @Override
    public String getRole() {
        return "OWNER";
    }
}
