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
public class Transferencia {
    private final int idTransferencia;
    private final int idCuentaProveniente;
    private final int idCuentaDestino;
    private final double monto;
    private final LocalDateTime fecha;
    private final String referencia;

    public Transferencia(int idTransferencia, int idCuentaProveniente, int idCuentaDestino, double monto, LocalDateTime fecha, String referencia) {
        this.idTransferencia = idTransferencia;
        this.idCuentaProveniente = idCuentaProveniente;
        this.idCuentaDestino = idCuentaDestino;
        this.monto = monto;
        this.fecha = fecha;
        this.referencia = referencia.isEmpty() ? "Transferencia generica" : referencia;
    }

    public int getIdTransferencia() {
        return idTransferencia;
    }

    public int getIdCuentaProveniente() {
        return idCuentaProveniente;
    }

    public int getIdCuentaDestino() {
        return idCuentaDestino;
    }

    public double getMonto() {
        return monto;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getReferencia() {
        return referencia;
    }
    
    @Override
    public String toString(){
        return idTransferencia + " | " + idCuentaProveniente + " - " + idCuentaDestino + " | " + monto + " (" + fecha + ") " + referencia;
    }
}
