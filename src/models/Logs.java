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
public class Logs {
    private final String usuario;
    private final LocalDateTime fecha;
    private final String estado;

    public Logs(String usuario, LocalDateTime fecha, boolean estado) {
        this.usuario = usuario;
        this.fecha = fecha;
        this.estado = estado ? "Activo" : "Inactivo";
    }

    public String getUsuario() {
        return usuario;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    
    
    
}
