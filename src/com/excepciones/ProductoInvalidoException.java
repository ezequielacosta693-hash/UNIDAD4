package com.excepciones;

public class ProductoInvalidoException extends RuntimeException {
    public ProductoInvalidoException(String msg){
        super(msg);
    }
}
