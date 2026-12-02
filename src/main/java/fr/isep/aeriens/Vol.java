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
        System.out.println("Vol " + numeroVol + " planifié avec succès de " + origine + " vers " + destination + ".");
    }

    public void annulerVol() {
        this.etat = "Annulé";
        System.out.println("Le vol " + numeroVol + " a bien été annulé.");
    }

    public void modifierVol(String origine, String destination, String dateHeureDepart, String dateHeureArrivee) {
        this.origine = origine;
        this.destination = destination;
        this.dateHeureDepart = dateHeureDepart;
        this.dateHeureArrivee = dateHeureArrivee;
        System.out.println("Mise à jour effectuée pour le vol " + numeroVol + ".");
    }

    public void listingPassager() {
        System.out.println("Liste des passagers pour le vol " + numeroVol + " :");
        if (passagerList.isEmpty()) {
            System.out.println("Aucun passager pour l'instant.");
            return;
        }
        for (Passager p : passagerList) {
            System.out.println("- " + p.getNom() + " (ID: " + p.getIdentifiant() + ")");
        }
    }

    // --- Méthodes de calcul de durée (Issue ia-autorisee) ---
    public long calculerDureeVolEnMinutes() {
        try {
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            java.time.LocalDateTime depart = java.time.LocalDateTime.parse(this.dateHeureDepart, formatter);
            java.time.LocalDateTime arrivee = java.time.LocalDateTime.parse(this.dateHeureArrivee, formatter);
            java.time.Duration duree = java.time.Duration.between(depart, arrivee);
            return duree.toMinutes();
        } catch (Exception e) {
            System.out.println("Erreur de format pour les dates du vol " + numeroVol);
            return -1;
        }
    }

    public void afficherDureeVol() {
        long minutes = calculerDureeVolEnMinutes();
        if (minutes >= 0) {
            long heures = minutes / 60;
            long minsRestantes = minutes % 60;
            System.out.println("Durée du vol " + numeroVol + " : " + heures + "h" + (minsRestantes < 10 ? "0" : "") + minsRestantes);
        }
    }

    // Gestion des associations du diagramme
    public void affecterAvion(Avion avion) {
        this.avion = avion;
    }

    public void affecterPilote(Pilote pilote) {
        this.pilote = pilote;
    }

    public void ajouterPersonnelCabine(PersonnelCabine personnel) {
        this.personnelCabineList.add(personnel);
    }

    public void ajouterPassager(Passager passager) {
        this.passagerList.add(passager);
    }

    // Getters et Setters de base
    public String getNumeroVol() {
        return numeroVol;
    }

    public void setNumeroVol(String numeroVol) {
        this.numeroVol = numeroVol;
    }

    public String getOrigine() {
        return origine;
    }

    public String getDestination() {
        return destination;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }
}