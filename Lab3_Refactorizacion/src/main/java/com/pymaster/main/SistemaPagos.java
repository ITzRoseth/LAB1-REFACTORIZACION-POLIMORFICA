package com.pymaster.main;

import com.pymaster.modelo.*;
import java.util.Scanner;
import com.pymaster.modelo.PagoPaypal;

public class SistemaPagos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MetodoPago metodo = null;

        System.out.println("=== SISTEMA DE PAGOS PAYMASTER ===");
        System.out.println("1. Efectivo");
        System.out.println("2. Tarjeta");
        System.out.println("3. PayPal");
        System.out.println("4. Criptomoneda");
        System.out.print("Seleccione una opción: ");

        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                metodo = new PagoEfectivo();
                break;
            case 2:
                metodo = new PagoTarjeta();
                break;
            case 3:
                metodo = new PagoPaypal();
                break;
            case 4:
                metodo = new PagoCripto();
                break;
            default:
                System.out.println("Opción inválida");
                System.exit(0);
        }

        System.out.print("Ingrese el monto a pagar: ");
        double monto = sc.nextDouble();

        //Polimorfismo
        metodo.realizarPago(monto);

        sc.close();
    }
}
