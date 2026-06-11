/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.Random;

/**
 *
 * @author mr-josh-40
 */
public class Cuenta {
    private Usuario usuario;
    private int numCuenta;
    private double saldo;
    private Cola<Alerta> alertas;
    private Cola<Deposito_Retiro> depositos;
    private Cola<Deposito_Retiro> retiros;

    public Cuenta(Usuario usuario) {
        this.usuario = usuario;
        this.numCuenta = crearNumCuenta();
        this.saldo = 0.0;
    }

    public Cola<Deposito_Retiro> getDepositos() {
        return depositos;
    }
    
    public Cola<Deposito_Retiro> getRetiros() {
        return retiros;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public int getNumCuenta() {
        return numCuenta;
    }

    public void setNumCuenta(int numCuenta) {
        this.numCuenta = numCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public boolean retirar(double cantidad){
        if(saldo < cantidad || saldo == 0)
            return false;
        
        saldo -= cantidad;
        return true;
    }
    
    public boolean depositar(double cantidad){
        if(cantidad <= 0)
            return false;
        
        saldo += cantidad;
        return true;
    }
    
    private int crearNumCuenta(){
        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        
        for(int i = 0; i < 16; i++)
            sb.append(r.nextInt(10));
        
        return Integer.parseInt(sb.toString());
    }

    public Cola<Alerta> getAlertas() {
        return alertas;
    }
        
    @Override
    public String toString(){
        return numCuenta + "/" + usuario.getUsuario() + " - " + usuario.getTipo() + (usuario.isActivo() ? " - Activo" : " - Inactivo");
    }
}
