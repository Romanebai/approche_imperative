package fr.algorithmie;
import java.util.Scanner;

public class InteractifSommeArithmetique {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int nb;

        do {
            System.out.print("Saisissez un chiffre: ");
            nb = scanner.nextInt();

        } while (nb < 1);

        int somme = 0;
        for (int i = 1; i <= nb; i++) {
            somme += i;
        }

        System.out.println("La somme de " + nb + " est " + somme);

        scanner.close();
    }

}

