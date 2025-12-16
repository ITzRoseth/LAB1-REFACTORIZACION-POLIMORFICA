package com.pymaster.modelo;

public class PagoEfectivo extends MetodoPago{
    @Override
    public void realizarPago(double monto){
        System.out.println("---- PAGO EN EFECTIVO ----");
        System.out.println("Validando Billetes...........");
        System.out.println("Pago resgitrado : $" + monto);
    }
}
