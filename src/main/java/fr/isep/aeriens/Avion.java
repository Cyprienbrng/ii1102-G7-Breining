package fr.isep.aeriens;

public class Avion {
    private String immatriculation;
    private String modele;
    private int capacite;

    public Avion(String immatriculation, String modele, int capacite) {
        this.immatriculation = immatriculation;
        this.modele = modele;
        this.capacite = capacite;
    }

    public boolean verifierDisponibilite(Vol vol) {
        // Vérification de la disponibilité pour le créneau du vol
        System.out.println("Vérification de la disponibilité de l'avion " + immatriculation);
        return true;
    }

    public void affecterVol(Vol vol) {
        if (verifierDisponibilite(vol)) {
            vol.affecterAvion(this);
            System.out.println("Avion " + immatriculation + " affecté au vol " + vol.getNumeroVol());
        } else {
            System.out.println("Avion indisponible pour ce vol.");
        }
    }

    // Getters et Setters
    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }
}
