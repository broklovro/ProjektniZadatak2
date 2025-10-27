package hr.lovro.brok.projekt.model;

import java.math.BigDecimal;

public non-sealed class ConcertEvent extends BasicEvent implements MogucnostProdajeKarata,Livestreamable {
    private String performer;
    private boolean prodaja;
    private boolean stream;

    public ConcertEvent(String name, BigDecimal ticketPrice, Integer totalTickets,String performer){
        super(name, ticketPrice, totalTickets);
        this.performer = performer;
    }
//name, ticketPrice, totalTickets, performer, prodaja

    public String getPerformer() {
        return performer;
    }

    public void setPerformer(String performer) {
        this.performer = performer;
    }



    public String getEventType(){
        return "Concert";
    }


    @Override
    public void ukljuciProdajuKarata(){
        prodaja=true;
        System.out.println("Prodaja karata je omogućena za koncert imena " + getName());
    }
    @Override
    public void iskljuciProdajuKarata(){
        prodaja=false;
        System.out.println("Prodaja karata je privremeno onemogućena za koncert imena " + getName());
    }

    @Override
    public void StartStream(){
        stream=true;
        System.out.println("Prijenos uživo je započeo");
    }
    @Override
    public void StopStream(){
        stream=false;
        System.out.println("Prijenos uživo je završen");
    }

}
