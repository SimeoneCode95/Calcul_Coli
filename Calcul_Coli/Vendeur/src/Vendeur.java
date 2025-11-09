/*Noms : Simeone Stellato et Alpha Loudat Baldet
        Sujet : Afficheur d'information sur des vendeurs
        Date : 24 novembre 2023
        */

public class Vendeur {
    private final String email;
    private final String province;
    private final String ville;
    private final String prenom;
    private final int id;
    private final double montantVentes;
    private final String nom;

    public Vendeur(int id, String prenom, String nom, String email, String province, String ville, double montantVentes) {
        this.id = id;
        this.montantVentes = montantVentes;
        this.nom = nom;
        this.email = email;
        this.province = province;
        this.ville = ville;
        this.prenom = prenom;
    }

    public int getId() {
        return id;
    }

    public double getMontantVentes() {
        return montantVentes;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public String getProvince() {
        return province;
    }

    public String getVille() {
        return ville;
    }
}



