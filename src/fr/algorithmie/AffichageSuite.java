package fr.algorithmie;
//EXERCICE AFFICHAGE SUITE avec boucle for et while
public class AffichageSuite {
    public static void main(String[] args) {

        //Utiliser une boucle for pour afficher les nbr de 1 à 10 inclus
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        //Utiliser une boucle for pour afficher les nbr pairs entre 0 et 10 inclus
        for (int i = 0; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        // Utiliser une boucle for pour afficher les nbr impairs entre 0 et 9
        for (int i = 0; i <= 10; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }

        //Utiliser une boucle while pour afficher les nbr de 1 à 10 inclus
        int i = 0;
        while (i < 10) {
            i++;
            System.out.print(i);
        }

        //Utiliser une boucle while pour afficher les nbr pairs entre 0 et 9 inclus
        int o = 0;
        while (o <= 9) {
            if (o % 2 == 0) {
                System.out.println(o);
            }
            o++;
        }
    }
}
