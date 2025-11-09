/*Noms : Simeone Stellato et Alpha Loudat Baldet
        Sujet : Calculateur de frais d'assurance
        Date : 20 novembre 2023
        */

public class ColiAssure extends Coli {
    private double fraisAssurance;

    public ColiAssure(double poids, char mode) {
        super(poids, mode);
        this.fraisAssurance = calculerFraisAssurance();
    }

    protected double calculerFraisAssurance() {
        double frais = super.calculerFrais();
        if (frais < 10.0) {
            return 4.45;
        } else if (frais <= 30.0) {
            return 5.95;
        } else {
            return 7.55;
        }
    }

    @Override
    public void affiche() {
        super.affiche();
        System.out.println("Frais d'assurance: $" + fraisAssurance);
    }
}
