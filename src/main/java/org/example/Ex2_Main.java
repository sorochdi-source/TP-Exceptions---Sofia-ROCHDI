package org.example;

import java.util.ArrayList;

public class Ex2_Main {
    public  static void main(String[] args) {

        ArrayList<CompteBancaire> CompteBancaireList=new ArrayList<CompteBancaire>();

        CompteBancaireList.add(new CompteBancaire(0,"Hassan Zyani", 19500));
        CompteBancaireList.add(new CompteBancaire(1,"Ahmed Idrissi", 200));
        CompteBancaireList.add(new CompteBancaire(2,"Adil Sbai", 7000));
        CompteBancaireList.add(new CompteBancaire(3,"Mohamed Alaoui", 0.5));
        CompteBancaireList.add(new CompteBancaire(4,"Reda Fathi", 6452));
        CompteBancaireList.add(new CompteBancaire(5,"Reda Ben", 98000));
        CompteBancaireList.add(new CompteBancaire(6,"Amina Fathi", 7551));
        CompteBancaireList.add(new CompteBancaire(7,"Sara Fathi", 540));
        CompteBancaireList.add(new CompteBancaire(8,"Malika Fathi", 8765));
        CompteBancaireList.add(new CompteBancaire(9,"Fatiha Fathi", 4526));


        CompteBancaireList.remove(8);

        CompteBancaire C0=CompteBancaireList.get(0);
        CompteBancaire C1=CompteBancaireList.get(1);
        CompteBancaire C2=CompteBancaireList.get(2);
        CompteBancaire C3=CompteBancaireList.get(3);
        CompteBancaire C4=CompteBancaireList.get(4);

        CompteBancaire c1;
        System.out.println(C3.getSolde());
        C1.TransfertArgent(C1,C4,200);
        System.out.println(C1.getSolde());
        System.out.println(C4.getSolde());

    }
}
