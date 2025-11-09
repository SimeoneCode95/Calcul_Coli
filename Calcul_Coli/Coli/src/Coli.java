/*Noms : Simeone Stellato et Alpha Loudat Baldet
        Sujet : Calculateur de frais d'assurance
        Date : 20 novembre 2023
        */

public class Coli {
    protected double poids;
    protected char mode;
    protected double frais;

    public Coli(double poids, char mode) {
        this.poids = poids;
        this.mode = mode;
        this.frais = calculerFrais();
    }

    protected double calculerFrais() {
        double frais = 0;
        if (poids <= 10) {
            switch (mode) {
                case 'A':
                    frais = 22.0;
                    break;
                case 'T':
                    frais = 14.5;
                    break;
                case 'E':
                    frais = 7.0;
                    break;
            }
        } else if (poids <= 20) {
            switch (mode) {
                case 'A':
                    frais = 32.0;
                    break;
                case 'T':
                    frais = 25.5;
                    break;
                case 'E':
                    frais = 17.0;
                    break;
            }
        } else {
            switch (mode) {
                case 'A':
                    frais = 47.0;
                    break;
                case 'T':
                    frais = 29.5;
                    break;
                case 'E':
                    frais = 22.0;
                    break;
            }
        }
        return frais;
    }

    public void affiche() {
        System.out.println("Poids: " + poids + " lb, Mode: " + mode + ", Frais: $" + frais);
    }
}
