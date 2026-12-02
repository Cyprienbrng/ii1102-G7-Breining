package fr.isep.aeriens;

public class Reservation {
    private String numeroReservation;
    private String dateReservation;
    private String statut;

    private Vol vol;
    private Passager passager;

    public Reservation(String num, String date, Vol vol, Passager passager) {
        this.numeroReservation = num;
        this.dateReservation = date;
        this.vol = vol;
        this.passager = passager;
        this.statut = "En attente";
    }

    public void confirmerReservation() {
        statut = "Confirmée";
        System.out.println("La reservation " + numeroReservation + " est confirmee.");
    }

    public void annulerReservation() {
        statut = "Annulée";
        System.out.println("Reservation annulee pour " + numeroReservation);
    }

    public void modifierReservation(String nouveauStatut) {
        statut = nouveauStatut;
    }

    // Getters de base
    public String getNumeroReservation() {
        return numeroReservation;
    }

    public String getDateReservation() {
        return dateReservation;
    }

    public String getStatut() {
        return statut;
    }

    public Vol getVol() {
        return vol;
    }

    public Passager getPassager() {
        return passager;
    }
}