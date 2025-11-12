package fr.algorithmie;
import java.util.Scanner;

public class InteractifPlusMoins {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int nb;
        int nbrCoups = 0;

        //Je choisis un nbr entre 1 et 100
        int myNumber = (int)Math.round(Math.random() * 100);
        //System.out.println("Mon nombre est " + myNumber);

        do {
            System.out.println("Essaie de trouver le nombre que j'ai choisi ");
            nb = scanner.nextInt();
            nbrCoups++;
        if (myNumber > nb) {
            System.out.println("Tu es en dessous de mon nbr");
        } else if (myNumber < nb) {
        System.out.println("Tu es au-dessus de mon nbr");
        }

        } while (nb != myNumber);
        System.out.println("BRAVO, mon nombre était " + myNumber + " tu as trouvé en " + nbrCoups + " coups");
        scanner.close();

    }
}