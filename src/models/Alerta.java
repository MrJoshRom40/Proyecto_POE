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
public class Alerta {
    private String message;
    private LocalDateTime fecha;
    private Cuenta cuenta;
    private TipoAlerta tipo;

    public Alerta(String message, LocalDateTime fecha, Cuenta cuenta, TipoAlerta tipo) {
        this.message = message;
        this.fecha = fecha;
        this.cuenta = cuenta;
        this.tipo = tipo;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public TipoAlerta getTipo() {
        return tipo;
    }

    public void setTipo(TipoAlerta tipo) {
        this.tipo = tipo;
    }   
}
 