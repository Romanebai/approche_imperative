package fr.algorithmie;
import java.util.Scanner;

public class InteractifPlusGrand {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int nb;
        int nbrGrand = Integer.MIN_VALUE;

        for(int i = 0; i < 10; i++){
            System.out.println("Entrer un nombre : ");
            nb = scanner.nextInt();
           if (nb > nbrGrand) {
               nbrGrand = nb;
           }
        }
        System.out.println("Votre nombre le plus grand est :" + nbrGrand);

        scanner.close();
    }
}
