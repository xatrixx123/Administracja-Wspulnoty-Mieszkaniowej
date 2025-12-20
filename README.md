# Projekt: Zarządzanie Wspólnotą Mieszkaniową

## Opis projektu
Jest to prosty program konsolowy w Javie służący do zarządzania mieszkaniami w wspólnocie mieszkaniowej.  
Program pozwala na:
- dodawanie mieszkań wraz z właścicielami,
- dodawanie płatności do mieszkań,
- dodawanie zgłoszeń serwisowych,
- wyszukiwanie mieszkań i wyświetlanie właściciela,
- usuwanie mieszkań.

Wszystkie dane są przechowywane w pamięci podczas działania programu.

---

## Wymagania funkcjonalne
1. **Mieszkania i właściciele**
    - Program inicjalizuje 20 przykładowych mieszkań z właścicielami.
    - Użytkownik może dodawać kolejne mieszkania.

2. **Płatności**
    - Możliwe metody płatności: **Gotówka**, **Karta**, **BLIK**.
    - Użytkownik wybiera metodę przy dodawaniu płatności do mieszkania.

3. **Zgłoszenia serwisowe**
    - Dostępne typy zgłoszeń: **Hydraulika, Elektryka, Ogrzewanie, Winda, Inne**.
    - Użytkownik wybiera typ przy dodawaniu zgłoszenia.

4. **Wyszukiwanie mieszkań**
    - Program umożliwia wyszukanie mieszkania po numerze.
    - Wyświetla informacje o właścicielu (imię i nazwisko).

5. **Usuwanie mieszkań**
    - Program pozwala usuwać mieszkania po numerze.

---

## Wykorzystane klasy i enumy
- **Person** – abstrakcyjna klasa bazowa dla właściciela mieszkania.
- **Owner** – dziedziczy po `Person`, reprezentuje właściciela mieszkania.
- **Apartment** – przechowuje informacje o numerze mieszkania, właścicielu, płatnościach i zgłoszeniach serwisowych.
- **HousingCommunity** – lista mieszkań, obsługa CRUD (dodaj, usuń, znajdź).
- **Payment** – reprezentuje płatność za mieszkanie.
- **PaymentType** – enum: **CASH, CARD, BLIK** z nazwą w języku polskim.
- **ServiceRequest** – zgłoszenie serwisowe.
- **RequestType** – enum: **PLUMBING, ELECTRICAL, HEATING, ELEVATOR, OTHER** z polskimi nazwami.

---

## Instrukcja uruchomienia
1. Sklonuj projekt lub otwórz w IDE (IntelliJ IDEA, Eclipse itp.).
2. Uruchom klasę `Main`.
3. Postępuj zgodnie z komunikatami w konsoli, aby:
    - dodać mieszkanie,
    - dodać płatność,
    - dodać zgłoszenie serwisowe,
    - wyszukać mieszkanie,
    - usunąć mieszkanie,
    - zakończyć program.

---

## Przykładowe użycie
1. Program startuje z 20 przykładowymi mieszkaniami (Owner Nr1, Owner Nr2, …).
2. Wybierając **Dodaj płatność**, użytkownik może wybrać metodę płatności.
3. Wybierając **Dodaj zgłoszenie**, użytkownik wybiera typ serwisu.
4. Wybierając **Znajdź mieszkanie**, program wypisuje imię i nazwisko właściciela.

---

## Uwagi
- Program działa w trybie konsolowym, wszystkie dane są przechowywane w pamięci.
- Polimorfizm jest użyty poprzez klasę abstrakcyjną `Person` i klasę `Owner`.
- Enumy `PaymentType` i `RequestType` zawierają polskie nazwy dla wygody użytkownika.
