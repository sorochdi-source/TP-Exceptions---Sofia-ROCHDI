package org.example;

public class NombreNegatifException extends Exception {
    public NombreNegatifException(String message) {
        super(message);
    }
}
//Une Exception personnalisée qui retourne un message
