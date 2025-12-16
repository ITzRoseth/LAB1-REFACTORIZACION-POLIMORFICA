package com.pymaster.modelo;


public class PagoTarjeta extends MetodoPago{
    @Override
    public void realizarPago(double monto){
        System.out.println("------ PAGO CON TARJETA ------");
        System.out.println("Conectando al Datafast.......");
        double comision = monto * 0.05;
        System.out.println("Cobro total a pagar (+ comision 5%): $"+ (monto + comision));

    }

}
