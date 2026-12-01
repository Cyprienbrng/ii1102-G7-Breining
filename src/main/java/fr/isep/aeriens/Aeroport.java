package fr.isep.aeriens;

import java.util.ArrayList;
import java.util.List;

public class Aeroport {
    private String nom;
    private String ville;
    private String description;
    private List<Vol> volsDepart;
    private List<Vol> volsArrivee;

    public Aeroport(String nom, String ville, String description) {
        this.nom = nom;
        this.ville = ville;
        this.description = description;
        this.volsDepart = new ArrayList<>();
        this.volsArrivee = new ArrayList<>();
    }

    public void affecterVol(Vol vol) {
        System.out.println("Aéroport " + nom + " associé au vol " + vol.getNumeroVol());
    }

    public String getNom() { return nom; }
    public String getVille() { return ville; }
}