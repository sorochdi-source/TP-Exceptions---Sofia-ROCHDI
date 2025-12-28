package org.example;


public class Ex1_Main {
    public static void main(String[] args) {
        int valeur = 0;

        //Mettre valeur =0 pour tester "getVal et decrementer à -1"

        try {
            EntierNaturel en = new EntierNaturel(valeur); //Si valeur>0 retourne "Nombre Naturel"
            System.out.println("La valeur de l'entier est " +en.getVal());
            en.decrementer();
            System.out.println("La valeur de l'entier est " +en.getVal());
        } catch (NombreNegatifException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("------------------------");

        //Mettre une valeur positive ou égal à 0 pour tester setVal à une valeur négative

        try {
            EntierNaturel en = new EntierNaturel(valeur);//Si valeur>0 retourne "Nombre Naturel"
            System.out.println("La valeur de l'entier est " +en.getVal());
            en.setVal(-1);
            System.out.println("La valeur de l'entier est " +en.getVal());
        }catch (NombreNegatifException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("------------------------");
        System.out.println("Fin du programme");

    }
}
