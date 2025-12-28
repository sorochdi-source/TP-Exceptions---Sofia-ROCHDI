package org.example;

public class CompteEpargne extends CompteBancaire
{
    int taux;
    public CompteEpargne()
    {
        super();
    }
    public int getTaux() {
        return taux;
    }

    public void setTaux(int taux) {
        this.taux = taux;
    }
}
