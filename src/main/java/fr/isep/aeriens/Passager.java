package fr.isep.aeriens;

import java.util.ArrayList;
import java.util.List;

public class Passager extends Personne {
    private String passeport;
    private List<Reservation> reservations;

    public Passager(String identifiant, String nom, String adresse, String contact, String passeport) {
        super(identifiant, nom, adresse, contact);
        this.passeport = passeport;
        this.reservations = new ArrayList<>();
    }

    public void reserverVol(Vol vol, String numeroReservation) {
        Reservation res = new Reservation(numeroReservation, "2026-12-03", "Confirmée", vol, this);
        reservations.add(res);
        vol.ajouterPassager(this);
        System.out.println("Réservation effectuée pour le passager " + nom);
    }

    public void annulerReservation(String numeroReservation) {
        reservations.removeIf(r -> r.getNumeroReservation().equals(numeroReservation));
        System.out.println("Réservation " + numeroReservation + " annulée.");
    }

    public List<Reservation> obtenirReservations() {
        return reservations;
    }

    public String getPasseport() {
        return passeport;
    }

    public void setPasseport(String passeport) {
        this.passeport = passeport;
    }
}