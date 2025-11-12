package fr.algorithmie;
import java.util.Scanner;

public class InteractifChiffresSuivants {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int nb;

        System.out.print("Entrez le nombre que vous voulez: ");
        nb = scanner.nextInt();

        System.out.println("Votre nombre est " + nb + " et la suite est: ");
        for (int i=1; i<=10; i++){
            System.out.println((nb+i) + " ");
        }

        scanner.close();
    }
}
