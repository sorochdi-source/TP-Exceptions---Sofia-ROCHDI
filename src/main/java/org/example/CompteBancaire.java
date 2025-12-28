package org.example;

import javax.lang.model.type.NullType;

public class CompteBancaire {
    public int getNumCompte() {
        return NumCompte;
    }

    public void setNumCompte(int numCompte) {
        NumCompte = numCompte;
    }

    int NumCompte;
    String NomTitulaire;
    double solde;

    public CompteBancaire() {

    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public CompteBancaire(int NumCompte, String NomTitulaire, double solde){
        this.NumCompte = NumCompte;
        this.NomTitulaire=NomTitulaire;
        this.solde=solde;
    }

    public void depotArgent(double montantDepot) {
            solde+=montantDepot;
        }
    public void retraitArgent(double montantRetrait) throws SoldeInsuffisantException {
            if(montantRetrait<=solde){
                solde-=montantRetrait;
            }else {
                throw new SoldeInsuffisantException("Solde Insuffisant choisir un montant inférieure à "+solde);
            }
    }
    public void AfficherSolde(){
           System.out.println("Le solde du compte est: "+solde);
    }
    void debiter(double montantTransfere){
        setSolde(this.solde-montantTransfere);
    }
    void crediter(double montantTransfere){
        setSolde(this.solde+montantTransfere);
    }
    boolean exister(CompteBancaire compteBancaire){
        if(compteBancaire == null){
            return false;
        }else  {
            return true;
        }
    }
    void exis(int numCompte){

    }

    public void TransfertArgent(CompteBancaire Debiteur, CompteBancaire Crediteur, double montantTransfere) throws SoldeInsuffisantException{
        if((exister(Debiteur)) && exister(Crediteur)) {
            if(getSolde() >= montantTransfere){
                Debiteur.debiter(montantTransfere);
                Crediteur.crediter(montantTransfere);
            }else
            {throw new SoldeInsuffisantException("Solde Insuffisant choisir un montant inférieure à"+getSolde());
        }
        }else
        {throw new CompteInexistantException("Compte enexistant");}
}
}
