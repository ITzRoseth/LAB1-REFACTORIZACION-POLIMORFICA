package com.pymaster.modelo;

// Paso 1: Definir la abstracción
public abstract class MetodoPago {
    // Este método es el "contrato". Todos los hijos DEBEN implementarlo.
    public abstract void realizarPago(double monto);
}