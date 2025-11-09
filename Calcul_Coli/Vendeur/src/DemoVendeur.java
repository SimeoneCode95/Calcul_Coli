/*Noms : Simeone Stellato et Alpha Loudat Baldet
        Sujet : Afficheur d'information sur des vendeurs
        Date : 24 novembre 2023
        */

import java.util.*;
import java.io.*;

public class DemoVendeur {
    //Creation de la liste pour importer les vendeurs apartir du fichier texte.
    private final List<Vendeur> vendeurs;

    public DemoVendeur() throws FileNotFoundException {
        vendeurs = new ArrayList<>();
        Scanner scanner = new Scanner(new File("FichierTestTP3.txt")); // On s'assure du chemin de où le fichier text est placé pour que les données soit recupérer
        scanner.nextLine(); // skip header line
        //Boucle While pour ajouter les vendeurs à la liste avec leurs informations.
        while (scanner.hasNextLine()) {
            String[] data = scanner.nextLine().split(",");
            int id = Integer.parseInt(data[0]);
            double montantVentes = Double.parseDouble(data[6]);
            String prenom = data[1];
            String nom = data[2];
            String email = data[3];
            String province = data[4];
            String ville = data[5];
            vendeurs.add(new Vendeur(id, prenom, nom, email, province, ville, montantVentes));
        }
        scanner.close();
    }
    //Méthode pour afficher les vendeurs par ID.
    public void afficherVendeursParId() {
        vendeurs.sort(Comparator.comparing(Vendeur::getId));
        for (Vendeur v : vendeurs) {
            System.out.println("ID: " + v.getId() + " ,Prenom : " + v.getPrenom() + " ,Nom de famille : " + v.getNom() + " ,Adress courriel : " + v.getEmail() +
                    " ,Province : " + v.getProvince() + " ,Ville : " + v.getVille() + ", Montant annuel de ventes: " + v.getMontantVentes() + "$");
        }
    }
        //Méthode pour afficher les vendeurs par leurs montant de ventes annuel.
    public void afficherVendeursParMontantVentes() {
        vendeurs.sort(Comparator.comparing(Vendeur::getMontantVentes));
        for (Vendeur v : vendeurs) {
            System.out.println("ID: " + v.getId() + " ,Prenom : " + v.getPrenom() + " ,Nom de famille : " + v.getNom() + " ,Adress courriel : " + v.getEmail() +
                    " ,Province : " + v.getProvince() + " ,Ville : " + v.getVille() + ", Montant annuel de ventes: " + v.getMontantVentes() + "$");
        }
    }
    //Méthode pour afficher le vendeur avec le plus haut montant de ventes annuel.
    public void afficherVendeurAvecPlusHautMontantVentes() {
        Vendeur maxVendeur = Collections.max(vendeurs, Comparator.comparing(Vendeur::getMontantVentes));
        System.out.println(" ID: " + maxVendeur.getId() + " ,Prenom : " + maxVendeur.getPrenom() + " ,Nom de famille : " + maxVendeur.getNom() + " ,Adress courriel : " + maxVendeur.getEmail() +
                " ,Province : " + maxVendeur.getProvince() + " ,Ville : " + maxVendeur.getVille() + " ,Montant annuel de ventes : " + maxVendeur.getMontantVentes() + "$");
    }
   //Méthode pour afficher le vendeur avec le plus bas montant de ventes annuel.
    public void afficherVendeurAvecPlusBasMontantVentes() {
        Vendeur minVendeur = Collections.min(vendeurs, Comparator.comparing(Vendeur::getMontantVentes));
        System.out.println("ID: " + minVendeur.getId() + " ,Prenom : " + minVendeur.getPrenom() + " ,Nom de famille : " + minVendeur.getNom() + " ,Adress courriel : " + minVendeur.getEmail() +
                " ,Province : " + minVendeur.getProvince() + " ,Ville : " + minVendeur.getVille() + ", Montant annuel de ventes: " + minVendeur.getMontantVentes() + "$");
    }

    public static void main(String[] args) {
        //Boucle Try pour gérer l'exception de ne pas trouver le fichier texte.
        try {
            DemoVendeur demo = new DemoVendeur();
            Scanner userInput = new Scanner(System.in);
            int action;
            do {
                System.out.println("Choisissez une action :");
                System.out.println("(1) Afficher la liste des vendeurs par ordre croissant de leurs identificateurs");
                System.out.println("(2) Afficher la liste des vendeurs par ordre croissant de leurs montants annuels de ventes");
                System.out.println("(3) Afficher les informations du vendeur avec le montant annuel de ventes le plus élevé");
                System.out.println("(4) Afficher les informations du vendeur avec le montant annuel de ventes le moins élevé");
                System.out.println("(0) Quitter l'application");
                action = userInput.nextInt();
                //Boucle Switch pour gérer les choix de l'utilisateur.
                switch (action) {
                    case 1:
                        demo.afficherVendeursParId();
                        break;
                    case 2:
                        demo.afficherVendeursParMontantVentes();
                        break;
                    case 3:
                        demo.afficherVendeurAvecPlusHautMontantVentes();
                        break;
                    case 4:
                        demo.afficherVendeurAvecPlusBasMontantVentes();
                        break;
                    case 0:
                        System.out.println("Au revoir !");
                        break;
                    default:
                        System.out.println("Action non reconnue. Veuillez réessayer.");
                        break;
                }
            } while (action != 0);
        } catch (FileNotFoundException e) {
            System.out.println("Le fichier spécifié n'a pas été trouvé.");
        }
    }
}
/*Resultat de l'exécution du programme :
Choisissez une action :
(1) Afficher la liste des vendeurs par ordre croissant de leurs identificateurs
(2) Afficher la liste des vendeurs par ordre croissant de leurs montants annuels de ventes
(3) Afficher les informations du vendeur avec le montant annuel de ventes le plus élevé
(4) Afficher les informations du vendeur avec le montant annuel de ventes le moins élevé
(0) Quitter l'application
1
ID: 100103 ,Prenom : Laurent ,Nom de famille : Fortin-Fournier ,Adress courriel : laurent.fortin-fournier@umontreal.ca ,Province : Colombie-Britannique� ,Ville : Vancouver, Montant annuel de ventes: 180000.0$
ID: 100218 ,Prenom : Kamba ,Nom de famille : Balanganayi ,Adress courriel : kamba.balanganayi@umontreal.ca ,Province : Ontario� ,Ville : Toronto, Montant annuel de ventes: 150000.0$
ID: 100257 ,Prenom : Liliane ,Nom de famille : Blouin-L�ger ,Adress courriel : liliane.blouin-leger@umontreal.ca ,Province : Colombie-Britannique� ,Ville : Victoria, Montant annuel de ventes: 100000.0$
ID: 100575 ,Prenom : Thiago Marra ,Nom de famille : Gomes ,Adress courriel : thiago.marra.gomes@umontreal.ca ,Province : Ontario� ,Ville : Toronto, Montant annuel de ventes: 180000.0$
ID: 100587 ,Prenom : Nathan-Ivanho� ,Nom de famille : Grondin-Richard ,Adress courriel : nathan-ivanhoe.grondin-richard@umontreal.ca ,Province : Qu�bec� ,Ville : Qu�bec, Montant annuel de ventes: 70000.0$
ID: 100650 ,Prenom : R�mi ,Nom de famille : Coulombe ,Adress courriel : remi.coulombe@umontreal.ca ,Province : Ontario� ,Ville : Toronto, Montant annuel de ventes: 140000.0$
ID: 100659 ,Prenom : Maxime ,Nom de famille : Desjardins ,Adress courriel : maxime.desjardins.2@umontreal.ca ,Province : Nouveau-Brunswick� ,Ville : Moncton, Montant annuel de ventes: 80000.0$
ID: 100706 ,Prenom : Ion ,Nom de famille : Movila ,Adress courriel : ion.movila@umontreal.ca ,Province : Colombie-Britannique� ,Ville : Vancouver, Montant annuel de ventes: 200000.0$
ID: 100707 ,Prenom : Jawad ,Nom de famille : Bourdi ,Adress courriel : jawad.bourdi@umontreal.ca ,Province : Qu�bec ,Ville : Montr�al, Montant annuel de ventes: 120000.0$
ID: 100711 ,Prenom : Maxime ,Nom de famille : Sabourin-Fournier ,Adress courriel : maxime.sabourin-fournier@umontreal.ca ,Province : Qu�bec� ,Ville : Qu�bec, Montant annuel de ventes: 100000.0$
ID: 100712 ,Prenom : Souleymane ,Nom de famille : Camara ,Adress courriel : souleymane.camara@umontreal.ca ,Province : Calgary ,Ville : Edmonton, Montant annuel de ventes: 80000.0$
ID: 100820 ,Prenom : Slim ,Nom de famille : Lanouar ,Adress courriel : slim.lanouar@umontreal.ca ,Province : Calgary ,Ville : Alberta�, Montant annuel de ventes: 100000.0$
ID: 100859 ,Prenom : Guillaume ,Nom de famille : Repka ,Adress courriel : guillaume.repka@umontreal.ca ,Province : Qu�bec ,Ville : Montr�al, Montant annuel de ventes: 220000.0$
ID: 100879 ,Prenom : Yano� ,Nom de famille : Roy Fitton ,Adress courriel : yanoe.roy-fitton@umontreal.ca ,Province : Calgary ,Ville : Edmonton, Montant annuel de ventes: 60000.0$
ID: 100881 ,Prenom : Christophe ,Nom de famille : Bouchard ,Adress courriel : christophe.bouchard.1@umontreal.ca ,Province : Qu�bec� ,Ville : Qu�bec, Montant annuel de ventes: 80000.0$
ID: 100883 ,Prenom : Alexandre ,Nom de famille : Dulong ,Adress courriel : alexandre.dulong@umontreal.ca ,Province : Manitoba� ,Ville : Winnipeg, Montant annuel de ventes: 160000.0$
ID: 100910 ,Prenom : Benjamin ,Nom de famille : Scott ,Adress courriel : scott.benjamin@umontreal.ca ,Province : Colombie-Britannique� ,Ville : Victoria, Montant annuel de ventes: 120000.0$
ID: 100914 ,Prenom : Mathieu ,Nom de famille : Guilbault ,Adress courriel : mathieu.guilbault.5@umontreal.ca ,Province : Ontario� ,Ville : Toronto, Montant annuel de ventes: 120000.0$
ID: 100916 ,Prenom : Greg Nathan ,Nom de famille : Ngongang Ouandji ,Adress courriel : greg.nathan.ngongang.ouandji@umontreal.ca ,Province : Qu�bec ,Ville : Montr�al, Montant annuel de ventes: 180000.0$
ID: 100960 ,Prenom : Lyes ,Nom de famille : Rahni ,Adress courriel : lyes.rahni@umontreal.ca ,Province : Nouveau-Brunswick� ,Ville : Moncton, Montant annuel de ventes: 100000.0$
ID: 100987 ,Prenom : Dave ,Nom de famille : Guy-Despatie ,Adress courriel : dave.guy-despatie@umontreal.ca ,Province : Nouveau-Brunswick� ,Ville : Fredericton, Montant annuel de ventes: 40000.0$
ID: 518044 ,Prenom : Mihailo ,Nom de famille : Djordjevic ,Adress courriel : mihailo.djordjevic@umontreal.ca ,Province : Calgary ,Ville : Alberta�, Montant annuel de ventes: 60000.0$
ID: 530060 ,Prenom : David ,Nom de famille : Augustin ,Adress courriel : david.augustin@umontreal.ca ,Province : Nouveau-Brunswick� ,Ville : Fredericton, Montant annuel de ventes: 70000.0$
Choisissez une action :
(1) Afficher la liste des vendeurs par ordre croissant de leurs identificateurs
(2) Afficher la liste des vendeurs par ordre croissant de leurs montants annuels de ventes
(3) Afficher les informations du vendeur avec le montant annuel de ventes le plus élevé
(4) Afficher les informations du vendeur avec le montant annuel de ventes le moins élevé
(0) Quitter l'application
2
ID: 100987 ,Prenom : Dave ,Nom de famille : Guy-Despatie ,Adress courriel : dave.guy-despatie@umontreal.ca ,Province : Nouveau-Brunswick� ,Ville : Fredericton, Montant annuel de ventes: 40000.0$
ID: 100879 ,Prenom : Yano� ,Nom de famille : Roy Fitton ,Adress courriel : yanoe.roy-fitton@umontreal.ca ,Province : Calgary ,Ville : Edmonton, Montant annuel de ventes: 60000.0$
ID: 518044 ,Prenom : Mihailo ,Nom de famille : Djordjevic ,Adress courriel : mihailo.djordjevic@umontreal.ca ,Province : Calgary ,Ville : Alberta�, Montant annuel de ventes: 60000.0$
ID: 100587 ,Prenom : Nathan-Ivanho� ,Nom de famille : Grondin-Richard ,Adress courriel : nathan-ivanhoe.grondin-richard@umontreal.ca ,Province : Qu�bec� ,Ville : Qu�bec, Montant annuel de ventes: 70000.0$
ID: 530060 ,Prenom : David ,Nom de famille : Augustin ,Adress courriel : david.augustin@umontreal.ca ,Province : Nouveau-Brunswick� ,Ville : Fredericton, Montant annuel de ventes: 70000.0$
ID: 100659 ,Prenom : Maxime ,Nom de famille : Desjardins ,Adress courriel : maxime.desjardins.2@umontreal.ca ,Province : Nouveau-Brunswick� ,Ville : Moncton, Montant annuel de ventes: 80000.0$
ID: 100712 ,Prenom : Souleymane ,Nom de famille : Camara ,Adress courriel : souleymane.camara@umontreal.ca ,Province : Calgary ,Ville : Edmonton, Montant annuel de ventes: 80000.0$
ID: 100881 ,Prenom : Christophe ,Nom de famille : Bouchard ,Adress courriel : christophe.bouchard.1@umontreal.ca ,Province : Qu�bec� ,Ville : Qu�bec, Montant annuel de ventes: 80000.0$
ID: 100257 ,Prenom : Liliane ,Nom de famille : Blouin-L�ger ,Adress courriel : liliane.blouin-leger@umontreal.ca ,Province : Colombie-Britannique� ,Ville : Victoria, Montant annuel de ventes: 100000.0$
ID: 100711 ,Prenom : Maxime ,Nom de famille : Sabourin-Fournier ,Adress courriel : maxime.sabourin-fournier@umontreal.ca ,Province : Qu�bec� ,Ville : Qu�bec, Montant annuel de ventes: 100000.0$
ID: 100820 ,Prenom : Slim ,Nom de famille : Lanouar ,Adress courriel : slim.lanouar@umontreal.ca ,Province : Calgary ,Ville : Alberta�, Montant annuel de ventes: 100000.0$
ID: 100960 ,Prenom : Lyes ,Nom de famille : Rahni ,Adress courriel : lyes.rahni@umontreal.ca ,Province : Nouveau-Brunswick� ,Ville : Moncton, Montant annuel de ventes: 100000.0$
ID: 100707 ,Prenom : Jawad ,Nom de famille : Bourdi ,Adress courriel : jawad.bourdi@umontreal.ca ,Province : Qu�bec ,Ville : Montr�al, Montant annuel de ventes: 120000.0$
ID: 100910 ,Prenom : Benjamin ,Nom de famille : Scott ,Adress courriel : scott.benjamin@umontreal.ca ,Province : Colombie-Britannique� ,Ville : Victoria, Montant annuel de ventes: 120000.0$
ID: 100914 ,Prenom : Mathieu ,Nom de famille : Guilbault ,Adress courriel : mathieu.guilbault.5@umontreal.ca ,Province : Ontario� ,Ville : Toronto, Montant annuel de ventes: 120000.0$
ID: 100650 ,Prenom : R�mi ,Nom de famille : Coulombe ,Adress courriel : remi.coulombe@umontreal.ca ,Province : Ontario� ,Ville : Toronto, Montant annuel de ventes: 140000.0$
ID: 100218 ,Prenom : Kamba ,Nom de famille : Balanganayi ,Adress courriel : kamba.balanganayi@umontreal.ca ,Province : Ontario� ,Ville : Toronto, Montant annuel de ventes: 150000.0$
ID: 100883 ,Prenom : Alexandre ,Nom de famille : Dulong ,Adress courriel : alexandre.dulong@umontreal.ca ,Province : Manitoba� ,Ville : Winnipeg, Montant annuel de ventes: 160000.0$
ID: 100103 ,Prenom : Laurent ,Nom de famille : Fortin-Fournier ,Adress courriel : laurent.fortin-fournier@umontreal.ca ,Province : Colombie-Britannique� ,Ville : Vancouver, Montant annuel de ventes: 180000.0$
ID: 100575 ,Prenom : Thiago Marra ,Nom de famille : Gomes ,Adress courriel : thiago.marra.gomes@umontreal.ca ,Province : Ontario� ,Ville : Toronto, Montant annuel de ventes: 180000.0$
ID: 100916 ,Prenom : Greg Nathan ,Nom de famille : Ngongang Ouandji ,Adress courriel : greg.nathan.ngongang.ouandji@umontreal.ca ,Province : Qu�bec ,Ville : Montr�al, Montant annuel de ventes: 180000.0$
ID: 100706 ,Prenom : Ion ,Nom de famille : Movila ,Adress courriel : ion.movila@umontreal.ca ,Province : Colombie-Britannique� ,Ville : Vancouver, Montant annuel de ventes: 200000.0$
ID: 100859 ,Prenom : Guillaume ,Nom de famille : Repka ,Adress courriel : guillaume.repka@umontreal.ca ,Province : Qu�bec ,Ville : Montr�al, Montant annuel de ventes: 220000.0$
Choisissez une action :
(1) Afficher la liste des vendeurs par ordre croissant de leurs identificateurs
(2) Afficher la liste des vendeurs par ordre croissant de leurs montants annuels de ventes
(3) Afficher les informations du vendeur avec le montant annuel de ventes le plus élevé
(4) Afficher les informations du vendeur avec le montant annuel de ventes le moins élevé
(0) Quitter l'application
3
 ID: 100859 ,Prenom : Guillaume ,Nom de famille : Repka ,Adress courriel : guillaume.repka@umontreal.ca ,Province : Qu�bec ,Ville : Montr�al ,Montant annuel de ventes : 220000.0$
Choisissez une action :
(1) Afficher la liste des vendeurs par ordre croissant de leurs identificateurs
(2) Afficher la liste des vendeurs par ordre croissant de leurs montants annuels de ventes
(3) Afficher les informations du vendeur avec le montant annuel de ventes le plus élevé
(4) Afficher les informations du vendeur avec le montant annuel de ventes le moins élevé
(0) Quitter l'application
4
ID: 100987 ,Prenom : Dave ,Nom de famille : Guy-Despatie ,Adress courriel : dave.guy-despatie@umontreal.ca ,Province : Nouveau-Brunswick� ,Ville : Fredericton, Montant annuel de ventes: 40000.0$
Choisissez une action :
(1) Afficher la liste des vendeurs par ordre croissant de leurs identificateurs
(2) Afficher la liste des vendeurs par ordre croissant de leurs montants annuels de ventes
(3) Afficher les informations du vendeur avec le montant annuel de ventes le plus élevé
(4) Afficher les informations du vendeur avec le montant annuel de ventes le moins élevé
(0) Quitter l'application
0
Au revoir !

Process finished with exit code 0
 */
