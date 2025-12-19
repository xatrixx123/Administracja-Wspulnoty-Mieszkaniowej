package Community.Model;

public abstract class Person {

    protected String firstName;
    protected String lastName;

    public Person(String firstName, String lastName) {
        if (firstName == null || lastName == null) {
            throw new IllegalArgumentException();
        }
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public abstract String getRole();
}
