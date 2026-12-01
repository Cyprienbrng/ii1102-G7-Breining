package fr.isep.aeriens;

import java.util.ArrayList;
import java.util.List;

public class Vol {
    private String numeroVol;
    private String origine;
    private String destination;
    private String dateHeureDepart;
    private String dateHeureArrivee;
    private String etat;

    // Associations du diagramme
    private Avion avion;
    private Pilote pilote;
    private List<PersonnelCabine> personnelCabineList;
    private List<Passager> passagerList;

    public Vol(String numeroVol, String origine, String destination, String dateHeureDepart, String dateHeureArrivee) {
        this.numeroVol = numeroVol;
        this.origine = origine;
        this.destination = destination;
        this.dateHeureDepart = dateHeureDepart;
        this.dateHeureArrivee = dateHeureArrivee;
        this.etat = "Planifié";
        this.personnelCabineList = new ArrayList<>();
        this.passagerList = new ArrayList<>();
    }

    public void planifierVol() {
        this.etat = "Planifié";
        System.out.println("Le vol " + numeroVol + " reliant " + origine + " à " + destination + " a été planifié.");
    }

    public void annulerVol() {
        this.etat = "Annulé";
        System.out.println("Le vol " + numeroVol + " a été annulé.");
    }

    public void modifierVol(String origine, String destination, String dateHeureDepart, String dateHeureArrivee) {
        this.origine = origine;
        this.destination = destination;
        this.dateHeureDepart = dateHeureDepart;
        this.dateHeureArrivee = dateHeureArrivee;
        System.out.println("Les informations du vol " + numeroVol + " ont été mises à jour.");
    }

    public void listingPassager() {
        System.out.println("=== Listing des passagers du vol " + numeroVol + " ===");
        for (Passager passager : passagerList) {
            System.out.println("- " + passager.getNom() + " (Passeport : " + passager.getIdentifiant() + ")");
        }
    }

    // Gestion des associations
    public void affecterAvion(Avion avion) {
        this.avion = avion;
        System.out.println("Avion " + avion.getImmatriculation() + " affecté au vol " + numeroVol);
    }

    public void affecterPilote(Pilote pilote) {
        this.pilote = pilote;
        System.out.println("Pilote " + pilote.getNom() + " affecté au vol " + numeroVol);
    }

    public void ajouterPersonnelCabine(PersonnelCabine personnel) {
        this.personnelCabineList.add(personnel);
        System.out.println("Personnel de cabine " + personnel.getNom() + " ajouté au vol " + numeroVol);
    }

    public void ajouterPassager(Passager passager) {
        this.passagerList.add(passager);
    }

    // Getters et Setters
    public String getNumeroVol() {
        return numeroVol;
    }

    public void setNumeroVol(String numeroVol) {
        this.numeroVol = numeroVol;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }
}