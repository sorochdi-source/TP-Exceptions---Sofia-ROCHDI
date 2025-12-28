package org.example;

public class CompteCourant extends CompteBancaire {

    double decouvert;

    public CompteCourant() {
        super();
    }

    public double getDecouvert() {
        return decouvert;
    }

    public void setDecouvert(double decouvert) {
        this.decouvert = decouvert;
    }
}
