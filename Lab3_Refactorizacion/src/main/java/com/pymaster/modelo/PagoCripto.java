package com.pymaster.modelo;

public class PagoCripto extends MetodoPago {

    @Override
    public void realizarPago(double monto) {
        System.out.println("--- PAGO CON CRIPTOMONEDA ---");
        System.out.println("Generando hash del bloque...");
        System.out.println("Calculando gas fee...");
        System.out.println("Transacción cripto de $" + monto + " confirmada.");
    }
}
