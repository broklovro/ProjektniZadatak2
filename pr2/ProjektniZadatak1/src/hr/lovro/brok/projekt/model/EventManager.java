package hr.lovro.brok.projekt.model;

import java.math.BigDecimal;

public class EventManager {
    private BasicEvent[] events;

    public EventManager(BasicEvent[] events) {
        this.events = events;
    }



    // vraća događaj s najskupljom ulaznicom
    public BasicEvent getMostExpensiveEvent() {
        BasicEvent mostExpensive = null;
        for (BasicEvent e : events) {
            if (e != null && (mostExpensive == null || e.getTicketPrice().compareTo(mostExpensive.getTicketPrice()) > 0)) {
                mostExpensive = e;
            }
        }
        return mostExpensive;
    }

    // vraća događaj s najjeftinijom ulaznicom (do-while verzija)
    public BasicEvent getCheapestEvent() {
        BasicEvent cheapest = null;
        int i = 0;

        // do-while se izvrši barem jednom
        do {
            BasicEvent e = events[i];

            if (e != null && (cheapest == null || e.getTicketPrice().compareTo(cheapest.getTicketPrice()) < 0)) {
                cheapest = e;
            }

            i++;
        } while (i < events.length);

        return cheapest;
    }

    public BasicEvent searchEventByName(String name) {
        int i = 0;

        while (i < events.length) {
            BasicEvent e = events[i];

            if (e != null && e.getName().equalsIgnoreCase(name)) {
                return e; // vraća odmah kad pronađe
            }

            i++; // povećava indeks
        }

        return null; // ako nije pronađen
    }



}
