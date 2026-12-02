package fr.isep.aeriens;

public class Personne {
    protected String identifiant;
    protected String nom;
    protected String adresse;
    protected String contact;

    public Personne(String identifiant, String nom, String adresse, String contact) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.adresse = adresse;
        this.contact = contact;
    }

    public void obtenirInfos() {
        System.out.println("Informations de la personne : " + nom + " (ID: " + identifiant + ")");
        System.out.println("Adresse : " + adresse);
        System.out.println("Contact : " + contact);
    }

    // Getters de base
    public String getIdentifiant() {
        return identifiant;
    }

    public String getNom() {
        return nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getContact() {
        return contact;
    }
}