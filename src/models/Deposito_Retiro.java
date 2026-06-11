/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDateTime;

/**
 *
 * @author mr-josh-40
 */
public class Deposito_Retiro {
    private final double monto;
    private final double saldoNuevo;
    private final LocalDateTime fecha;

    public Deposito_Retiro(double monto, double saldoNuevo, LocalDateTime fecha) {
        this.monto = monto;
        this.saldoNuevo = saldoNuevo;
        this.fecha = fecha;
    }

    public double getMonto() {
        return monto;
    }

    public double getSaldoNuevo() {
        return saldoNuevo;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }
}
