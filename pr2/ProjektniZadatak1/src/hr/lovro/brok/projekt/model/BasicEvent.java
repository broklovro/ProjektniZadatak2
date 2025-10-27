package hr.lovro.brok.projekt.model;

import java.math.BigDecimal;

public abstract class BasicEvent {
    private String name;
    private BigDecimal ticketPrice;
    private Integer totalTickets;

    public BasicEvent(String name, BigDecimal ticketPrice, Integer totalTickets) {
        this.name = name;
        this.ticketPrice = ticketPrice;
        this.totalTickets = totalTickets;
    }

    public void setName(String name) {

        this.name = name;
    }

    public void setTicketPrice(BigDecimal ticketPrice) {

        this.ticketPrice = ticketPrice;
    }

    public void setTotalTickets(Integer totalTickets) {

        this.totalTickets = totalTickets;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getTicketPrice() {
        return ticketPrice;
    }

    public Integer getTotalTickets() {
        return totalTickets;
    }


    public abstract String getEventType();


}
