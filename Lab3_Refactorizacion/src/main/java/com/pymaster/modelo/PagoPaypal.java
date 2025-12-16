package com.pymaster.modelo;

public class PagoPaypal extends MetodoPago{
    @Override
    public void realizarPago(double monto){
        System.out.println("---- PAGO CON PAYPAL ----");
        System.out.println("Procesando Transaccion....");
        System.out.println("Transaccion de $" + monto + "completada...");
    }
}
