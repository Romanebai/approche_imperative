package fr.algorithmie;
import java.util.Scanner;

public class InteractifStockageNombre {
    public static void main(String[] args) {
        // Programme avec menu suivant:
        // Option 1 : Ajouter un nbr
        // Option 2 : Afficher les nbr existants

        Scanner scanner = new Scanner(System.in);
        int nb;
        int [] tableau = new int[5];
        int index = 0;

        while (true) {
            System.out.println("_MENU_");
            System.out.println("1. Ajouter un nombre");
            System.out.println("2. Afficher le tableau");
            System.out.print("Votre choix est le : ");
            int choix = scanner.nextInt();

            switch (choix) {
                case 1:
                    System.out.println("Quel nombre souhaitez-vous ajouter? ");
                    nb = scanner.nextInt();
                    if (index >= tableau.length) {
                        int[] tableau2 = new int[tableau.length + 1];
                        for (int i = 0; i < tableau.length; i++) {
                            tableau2[i] = tableau[i];
                        }
                        tableau = tableau2;
                    }
                        tableau[index] = nb;
                        index++;
                    break;
                case 2:
                    for (int i = 0; i < tableau.length; i++) {
                        System.out.println(tableau[i]);
                    }
                    break;
                default:
                    System.out.println("Choix invalide.");
                    break;
            }
        }

        // L'user choisit une option dans le menu
        // Option 1 : Demande un nbr à l'user et l'ajoute à un tableau
        // Option 2 : Affiche le contenu du tableau
        // Si le tableau est plein => Algo pour agrandir le tableau

    }
}
