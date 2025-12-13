package Community.Enums;

public enum RequestType {
    PLUMBING("Hydraulika"),
    ELECTRICAL("Elektryka"),
    HEATING("Ogrzewanie"),
    ELEVATOR("Winda"),
    OTHER("Inne");

    private final String translation;

    RequestType(String translation) {
        this.translation = translation;
    }

    public String getTranslation() {
        return translation;
    }
}