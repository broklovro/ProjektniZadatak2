package hr.lovro.brok.projekt.model;

public sealed interface MogucnostProdajeKarata permits ConcertEvent {

    void ukljuciProdajuKarata();
    void iskljuciProdajuKarata();

}
