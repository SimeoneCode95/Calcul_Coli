/*Noms : Simeone Stellato et Alpha Loudat Baldet
        Sujet : Calculateur de frais d'assurance
        Date : 20 novembre 2023
        */

public class TestColi {
    public static void main(String[] args) {
        Coli coli1 = new Coli(21, 'A');
        Coli coli2 = new Coli(15, 'T');
        Coli coli3 = new Coli(10, 'E');

        ColiAssure coliAssure1 = new ColiAssure(21, 'A');
        ColiAssure coliAssure2 = new ColiAssure(15, 'T');
        ColiAssure coliAssure3 = new ColiAssure(10, 'E');

        coli1.affiche();
        coli2.affiche();
        coli3.affiche();
        System.out.println();

        coliAssure1.affiche();
        System.out.println("Frais d'expédition Coli1: $" + coliAssure1.calculerFrais());
        System.out.println("Frais d'expédition avec assurance Coli1: $" + (coliAssure1.calculerFrais() + coliAssure1.calculerFraisAssurance()));
        System.out.println();

        coliAssure2.affiche();
        System.out.println("Frais d'expédition Coli2: $" + coliAssure2.calculerFrais());
        System.out.println("Frais d'expédition avec assurance Coli2: $" + (coliAssure2.calculerFrais() + coliAssure2.calculerFraisAssurance()));
        System.out.println();

        coliAssure3.affiche();
        System.out.println("Frais d'expédition Coli3: $" + coliAssure3.calculerFrais());
        System.out.println("Frais d'expédition avec assurance Coli3: $" + (coliAssure3.calculerFrais() + coliAssure3.calculerFraisAssurance()));
        System.out.println();
    }
}
/*Resultat
Poids: 21.0 lb, Mode: A, Frais: $47.0
Poids: 15.0 lb, Mode: T, Frais: $25.5
Poids: 10.0 lb, Mode: E, Frais: $7.0

Poids: 21.0 lb, Mode: A, Frais: $47.0
Frais d'assurance: $7.55
Frais d'expédition Coli1: $47.0
Frais d'expédition avec assurance Coli1: $54.55

Poids: 15.0 lb, Mode: T, Frais: $25.5
Frais d'assurance: $5.95
Frais d'expédition Coli2: $25.5
Frais d'expédition avec assurance Coli2: $31.45

Poids: 10.0 lb, Mode: E, Frais: $7.0
Frais d'assurance: $4.45
Frais d'expédition Coli3: $7.0
Frais d'expédition avec assurance Coli3: $11.45


Process finished with exit code 0

 */