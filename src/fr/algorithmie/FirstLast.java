package fr.algorithmie;

public class FirstLast {
    public static void main(String[] args) {
        int[] tableau = {2, 7, 3, 6, 1, 2};

        //TRUE Si la longueur du tableau est supérieure ou égale à 1, que la première valeure = la dernière
        boolean result = tableau.length >= 1 && tableau[0] == tableau[tableau.length -1];
        System.out.println(result);
    }
}
