package Community.Enums;

public enum PaymentType {
    CASH("Gotówka"),
    CARD("Karta"),
    BLIK("BLIK");

    private final String translation;

    PaymentType(String translation) {
        this.translation = translation;
    }

    public String getTranslation() {
        return translation;
    }
}
