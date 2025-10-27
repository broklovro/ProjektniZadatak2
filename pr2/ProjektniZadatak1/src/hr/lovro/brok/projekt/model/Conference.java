package hr.lovro.brok.projekt.model;
import java.math.BigDecimal;


public class Conference extends BasicEvent implements Livestreamable{
    private String subject  ;
    private boolean stream;

    private Conference(ConferenceBuilder builder){
        super(builder.name,builder.ticketPrice,builder.totalTickets);
        this.subject=builder.subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getEventType(){
        return "Conference";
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

    public static class ConferenceBuilder{
        private final String name;
        private final String subject;

        private BigDecimal ticketPrice = BigDecimal.ZERO;
        private Integer totalTickets = 0;


        public ConferenceBuilder(String name, String subject){
            this.name = name;
            this.subject = subject;
        }

        public ConferenceBuilder ticketPrice(BigDecimal ticketPrice){
            this.ticketPrice = ticketPrice;
            return this;
        }
        public ConferenceBuilder totalTickets(Integer totalTickets){
            this.totalTickets = totalTickets;
            return this;
        }
        public Conference build(){
            return new Conference(this);
        }
    }


}
