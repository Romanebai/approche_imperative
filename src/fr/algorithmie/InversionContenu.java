package fr.algorithmie;

import java.util.Arrays;
//A FAIRE
//Créer un tableau arrayCopy et copier tous les éléments de array dans arrayCopy mais dans l’ordre inverse.
//Afficher l’ensemble des éléments des 2 tableaux
public class InversionContenu {
    public static void main(String[] args) {
        int[] array = {1, 15, -3, 0, 8, 7, 4, -2, 28, 7, -1, 17, 2, 3, 0, 14, -4};
        System.out.println(Arrays.toString(array));

        int[] arrayCopy = reverse(array);
        System.out.println(Arrays.toString(arrayCopy));
    }
    
    static int[] reverse(int[] array) {
        int[] newArray = new int[array.length];

        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[array.length - 1 - i];
        }

        return newArray;
    }
}
