package com.excepciones;

public class Producto {
    public Producto(double precio){
        if(precio <= 0){
            throw new ProductoInvalidoException("Precio inválido");
        }
    }
}
