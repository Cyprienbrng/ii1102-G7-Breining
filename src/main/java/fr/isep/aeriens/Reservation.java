package fr.isep.aeriens;

public class Reservation {
    private String numeroReservation;
    private String dateReservation;
    private String statut;
    private Vol vol;
    private Passager passager;

    public Reservation(String numeroReservation, String dateReservation, String statut, Vol vol, Passager passager) {
        this.numeroReservation = numeroReservation;
        this.dateReservation = dateReservation;
        this.statut = statut;
        this.vol = vol;
        this.passager = passager;
    }

    public void confirmerReservation() {
        this.statut = "Confirmée";
        System.out.println("Réservation " + numeroReservation + " confirmée.");
    }

    public void annulerReservation() {
        this.statut = "Annulée";
        System.out.println("Réservation " + numeroReservation + " annulée.");
    }

    public void modifierReservation(String nouveauStatut) {
        this.statut = nouveauStatut;
        System.out.println("Réservation " + numeroReservation + " modifiée.");
    }

    public String getNumeroReservation() { return numeroReservation; }
    public String getStatut() { return statut; }
    public Vol getVol() { return vol; }
}