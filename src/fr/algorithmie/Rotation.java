package fr.algorithmie;
import java.util.Arrays;

public class Rotation {
    public static void main(String[] args) {
        int[] tableau = {6, 3, 8, 2, 9, 1};


        // Vérifier que le tableau n'est pas vide
        if (tableau.length > 1) {
            int lastValue = tableau[tableau.length - 1];

            for (int i = tableau.length - 1; i > 0; i--) {
                tableau[i] = tableau[i - 1];
            }

            tableau[0] = lastValue;
        }

        System.out.println(Arrays.toString(tableau));
    }
}
