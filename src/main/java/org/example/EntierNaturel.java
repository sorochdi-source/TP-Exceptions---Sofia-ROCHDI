package org.example;

public class EntierNaturel {
    int val;
    public EntierNaturel(int val) throws NombreNegatifException {
        this.val = val;
        if(val>=0){
            System.out.println("Nombre Naturel");
        }else{
            throw new NombreNegatifException("Nombre non Naturel (EntierNaturel2)");
        }
    }
    public int getVal(){
        return val;
    }
    public void setVal(int val) throws NombreNegatifException {
        this.val = val;
        if(val<0){
            throw new NombreNegatifException("Valeur introduite est négative (setVal)");
        }
    }
    public void decrementer() throws NombreNegatifException {
        this.val =val-1;
        if(val<0){
            throw new NombreNegatifException("Valeur introduite est négative (decrementer)");
        }
    }
}
