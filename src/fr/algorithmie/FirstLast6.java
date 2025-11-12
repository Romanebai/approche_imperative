package fr.algorithmie;

public class FirstLast6 {
    public static void main(String[] args) {
        int[] tableau = {6, 3, 8, 2, 9, 1};

        //TRUE Si la longueur du tableau est supérieure à 0, que le premier index égale 6, que le dernier index = 6
        boolean result = tableau.length > 0 && tableau[0] == 6 || tableau[tableau.length -1] == 6;
        System.out.println(result);
    }
}
