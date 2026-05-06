package com.excepciones;

import java.io.*;

public class App {
    public static void main(String[] args) {

        try {
            int num = Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
            System.out.println(e.getClass().getName());
        }

        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Limpieza final");
        }

        try {
            int n = Integer.parseInt("0");
            int res = 100 / n;
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Error de cálculo o conversión");
        }

        try {
            registrarUsuario("", -1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        CuentaBancaria c = new CuentaBancaria(100);
        try {
            c.retirar(200);
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }

        try {
            Producto p = new Producto(-10);
        } catch (ProductoInvalidoException e) {
            System.out.println(e.getMessage());
        }

        try (BufferedReader br = new BufferedReader(new FileReader("personas.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer archivo");
        }
    }

    public static void registrarUsuario(String nombre, int edad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre inválido");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
    }
}
