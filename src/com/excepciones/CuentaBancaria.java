package com.excepciones;

public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double s){
        saldo = s;
    }

    public void retirar(double monto) throws SaldoInsuficienteException {
        if(monto > saldo){
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
        saldo -= monto;
    }
}
