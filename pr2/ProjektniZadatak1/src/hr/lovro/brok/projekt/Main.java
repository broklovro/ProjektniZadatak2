package hr.lovro.brok.projekt;

import hr.lovro.brok.projekt.model.*;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    private static final int NUMBER_OF_EVENTS = 5;

    static void main() {
        Scanner sc = new Scanner(System.in);
        BasicEvent[] events = new BasicEvent[NUMBER_OF_EVENTS];
        EventRecord[] eventRecords = new EventRecord[NUMBER_OF_EVENTS];

        for (int i = 0; i < NUMBER_OF_EVENTS; i++) {
            System.out.println("Unesite tip " + (i + 1) + ". događaja (1. - Koncert / 2. Konferencija)" );
            Integer tip = sc.nextInt();
            sc.nextLine(); // očisti Enter
            System.out.println("Unesite ime događaja:");
            String name = sc.nextLine();

            if(tip==1) { //KONCERT//
                System.out.println("Želite li da se ulaznice za ovaj koncert naplaćuju? (DA/NE)");
                String answer = sc.nextLine();
                BigDecimal ticketPrice = BigDecimal.ZERO;
                Integer totalTickets = 0;

                if(answer.equalsIgnoreCase("DA")) {
                    System.out.println("Unesite cijenu pojedine karte:");
                    ticketPrice = sc.nextBigDecimal();
                    sc.nextLine(); // očisti Enter

                    System.out.println("Unesite maksimalni broj ulaznica u prodaji:");
                     totalTickets = sc.nextInt();
                    sc.nextLine(); // očisti Enter
                }
                else {
                    System.out.println("U redu, ulaz se ne naplaćuje.");

                }
                // Dodatni atribut koncerta
                System.out.println("Unesite performer-a koncerta:");
                String performer = sc.nextLine();

                // Kreiraj objekt koncerta
                ConcertEvent concert = new ConcertEvent(name, ticketPrice, totalTickets, performer);

                // Aktiviraj ili deaktiviraj prodaju putem interface-a
                if (answer.equalsIgnoreCase("DA")) {
                    concert.ukljuciProdajuKarata();
                } else {
                    concert.iskljuciProdajuKarata();
                }
                // 🔹 Pitanje za livestream
                System.out.println("Želite li pokrenuti prijenos uživo za ovaj koncert? (DA/NE)");
                String streamAnswer = sc.nextLine();
                if (streamAnswer.equalsIgnoreCase("DA")) {
                    concert.StartStream();
                }
                else if (streamAnswer.equalsIgnoreCase("NE")) {
                    concert.StopStream();
                }
                else{
                    System.out.println("Molim Vas da unesete DA ili NE");
                }
                events[i] = concert;
                eventRecords[i] = new EventRecord(events[i].getName()); // spremanje ime

            }
            else if(tip==2) {
                System.out.println("Za konferenciju naplata karata nije moguća.");
                BigDecimal ticketPrice = BigDecimal.ZERO;
                Integer totalTickets = 0;
                // Tema konferencije
                System.out.println("Unesite temu konferencije:");
                String subject = sc.nextLine();

                // Kreiraj objekt konferencije
                Conference conference = new Conference.ConferenceBuilder(name,subject).build();

                // Livestream opcija
                System.out.println("Želite li odmah započeti prijenos uživo za ovu konferenciju? (DA/NE)");
                String streamAnswer = sc.nextLine();
                if (streamAnswer.equalsIgnoreCase("DA")) {
                    conference.StartStream();
                }
                else if (streamAnswer.equalsIgnoreCase("NE")) {
                    conference.StopStream();
                }
                else{
                    System.out.println("Molim Vas da unesete DA ili NE");
                }

                // Spremi konferenciju u niz
                events[i] = conference;
                eventRecords[i] = new EventRecord(events[i].getName()); // spremanje ime

            }
            else {
                System.out.println("Nepoznat tip događaja. Pokušajte ponovo.");
                i--; // ponovi iteraciju
                continue;            }
        }
        System.out.println("\nSva unesena imena događaja:");
        for (EventRecord r : eventRecords) {
            System.out.println(r.name());
        }

        EventManager manager = new EventManager(events);
        BasicEvent mostExpensive = manager.getMostExpensiveEvent();
        BasicEvent cheapest = manager.getCheapestEvent();
        System.out.println("Želite li pretražiti događaj prema imenu(DA/NE");
        String answerS = sc.nextLine();
        if(answerS.equalsIgnoreCase("DA")) {
            System.out.println("Unesite ime događaja koji želite pretražiti");
            String searchAnswer = sc.nextLine();
            BasicEvent searchresult = manager.searchEventByName(searchAnswer);
            System.out.println("Traženi događaj je: ");
            if (searchresult != null) {
                System.out.println(
                        "Naziv: " + searchresult.getName() +
                                ", Tip događaja: " + searchresult.getEventType() +
                                ", Cijena karte: " + searchresult.getTicketPrice() + " EUR"
                );
            } else {
                System.out.println("Događaj s tim imenom nije pronađen.");
            }
        }




// 4. Ispis najskupljeg i najjeftinijeg događaja
        System.out.println("\nDogađaj s najskupljom ulaznicom:");
        if (mostExpensive != null) {
            System.out.println(
                    "Naziv: " + mostExpensive.getName() +
                            ", Tip događaja: " + mostExpensive.getEventType() +
                            ", Cijena karte: " + mostExpensive.getTicketPrice() + " EUR"
            );
        }

        System.out.println("\nDogađaj s najjeftinijom ulaznicom:");
        if (cheapest != null) {
            System.out.println(
                    "Naziv: " + cheapest.getName() +
                            ", Tip događaja: " + cheapest.getEventType() +
                            ", Cijena karte: " + cheapest.getTicketPrice() + " EUR"
            );
        }

}
}