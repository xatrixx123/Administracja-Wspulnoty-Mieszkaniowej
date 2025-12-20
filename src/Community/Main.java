package Community;

import Community.Model.*;
import Community.Enums.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        HousingCommunity community = new HousingCommunity();
        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 20; i++) {
            Owner owner = new Owner("Owner", "Nr" + i);
            Apartment apartment = new Apartment(i, owner);
            apartment.addPayment(new Payment(400 + i, PaymentType.BLIK));
            apartment.addServiceRequest(new ServiceRequest(RequestType.PLUMBING));
            community.addApartment(apartment);
        }

        boolean running = true;

        while (running) {
            System.out.println("\n1. Dodaj mieszkanie");
            System.out.println("2. Dodaj płatność do mieszkania");
            System.out.println("3. Dodaj zgłoszenie serwisowe");
            System.out.println("4. Znajdź mieszkanie");
            System.out.println("5. Usuń mieszkanie");
            System.out.println("6. Zakończ");
            System.out.print("Wybór: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Numer mieszkania: ");
                    int number = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Imię właściciela: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Nazwisko właściciela: ");
                    String lastName = scanner.nextLine();

                    Owner owner = new Owner(firstName, lastName);
                    Apartment apartment = new Apartment(number, owner);
                    community.addApartment(apartment);

                    System.out.println("Dodano mieszkanie.");
                }

                case 2 -> {
                    System.out.print("Numer mieszkania: ");
                    int number = scanner.nextInt();
                    scanner.nextLine();

                    Apartment apartment = community.findApartment(number);
                    if (apartment != null) {
                        System.out.println("Wybierz metodę płatności:");
                        System.out.println("1. Gotówka");
                        System.out.println("2. Karta");
                        System.out.println("3. BLIK");
                        int paymentChoice = scanner.nextInt();
                        scanner.nextLine();

                        PaymentType type = switch (paymentChoice) {
                            case 1 -> PaymentType.CASH;
                            case 2 -> PaymentType.CARD;
                            case 3 -> PaymentType.BLIK;
                            default -> PaymentType.CASH;
                        };

                        apartment.addPayment(new Payment(type));
                        System.out.println("Dodano płatność.");
                    }
                }

                case 3 -> {
                    System.out.print("Numer mieszkania: ");
                    int number = scanner.nextInt();
                    scanner.nextLine();

                    Apartment apartment = community.findApartment(number);
                    if (apartment != null) {
                        System.out.println("Wybierz typ zgłoszenia:");
                        System.out.println("1. Hydraulika");
                        System.out.println("2. Elektryka");
                        System.out.println("3. Ogrzewanie");
                        System.out.println("4. Winda");
                        System.out.println("5. Inne");
                        int requestChoice = scanner.nextInt();
                        scanner.nextLine();

                        RequestType type = switch (requestChoice) {
                            case 1 -> RequestType.PLUMBING;
                            case 2 -> RequestType.ELECTRICAL;
                            case 3 -> RequestType.HEATING;
                            case 4 -> RequestType.ELEVATOR;
                            default -> RequestType.OTHER;
                        };

                        apartment.addServiceRequest(new ServiceRequest(type));
                        System.out.println("Dodano zgłoszenie serwisowe.");
                    }
                }

                case 4 -> {
                    System.out.print("Podaj numer mieszkania: ");
                    int number = scanner.nextInt();
                    scanner.nextLine();

                    Apartment apartment = community.findApartment(number);
                    if (apartment != null) {
                        System.out.println("Mieszkanie istnieje.");
                    } else {
                        System.out.println("Nie znaleziono mieszkania.");
                    }
                }

                case 5 -> {
                    System.out.print("Podaj numer mieszkania do usunięcia: ");
                    int number = scanner.nextInt();
                    scanner.nextLine();

                    community.removeApartment(number);
                    System.out.println("Usunięto mieszkanie (jeśli istniało).");
                }

                case 6 -> running = false;

                default -> System.out.println("Nieprawidłowy wybór.");
            }
        }
        scanner.close();
    }
}