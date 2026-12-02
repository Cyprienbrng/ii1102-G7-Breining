package fr.isep.aeriens;

public class PersonnelCabine extends Employe {
    private String qualification;

    public PersonnelCabine(String identifiant, String nom, String adresse, String contact, String numeroEmploye, String dateEmbauche, String qualification) {
        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);
        this.qualification = qualification;
    }

    @Override
    public String obtenirRole() {
        return "Personnel de cabine";
    }

    public void affecterVol(Vol vol) {
        vol.ajouterPersonnelCabine(this);
        System.out.println("Personnel de cabine affecté au vol " + vol.getNumeroVol());
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }
}