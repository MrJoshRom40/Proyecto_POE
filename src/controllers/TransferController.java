/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import globalData.GlobalData;
import java.time.LocalDate;
import java.time.LocalDateTime;
import models.Alerta;
import models.Cola;
import models.Cuenta;
import models.TipoAlerta;
import models.TipoUsuario;
import models.Transferencia;

/**
 *
 * @author mr-josh-40
 */
public class TransferController {
    private static int idCounter = 0;//Contador de id unico para la transferencia
    
    //Todos los usuarios lo pueden usar
    public static String transferir(Cuenta cuentaOrigen, int numCuentaDestino, double monto, String referencia){
        Cuenta cuentaDestino = null;
        
        for(Cuenta c : GlobalData.cuentas){
            if(c != null && c.getNumCuenta() == numCuentaDestino){
                cuentaDestino = c;
                break;
            }
        }
        
        if(cuentaDestino == null)
            return "Cuenta destino no valida";
        
        if(cuentaOrigen == cuentaDestino)
            return "No te puedes transferir a ti mismo";
               
        if(!cuentaOrigen.getUsuario().isActivo())
            return "Tu cuenta esta Inactiva, no puedes transferir";
                        
        if(!cuentaDestino.getUsuario().isActivo())
            return "La cuenta destino esta Inactiva, no puedes transferir";
        
        if(monto <= 0)
            return "Monto invalido";
                
        if(cuentaOrigen.getSaldo() < monto)
            return "Saldo insuficiente";
        
        if(GlobalData.config.getMontoMaximo() < monto)
            return "Puedes transferir maximo " + GlobalData.config.getMontoMaximo();
        
        cuentaDestino.depositar(monto);
        cuentaOrigen.retirar(monto);
        
        Transferencia t = new Transferencia(idCounter, cuentaOrigen.getNumCuenta(), cuentaDestino.getNumCuenta(), monto, LocalDateTime.now(), referencia);
        GlobalData.transferencias.encolar(t);
        idCounter++;
        
        Alerta a = new Alerta("Haz recibido $" + monto + " de " + cuentaOrigen.getNumCuenta(), LocalDateTime.now(), cuentaDestino, TipoAlerta.RECIBIR_DINERO);
        cuentaDestino.getAlertas().encolar(a);
        
        for(Cuenta c : GlobalData.cuentas){
            if(c.getUsuario().getTipo() == TipoUsuario.AUDITOR || c.getUsuario().getTipo() == TipoUsuario.ADMINISTRADOR){
                Alerta a2 = new Alerta(cuentaOrigen.getNumCuenta() + " ( Trans. $" + monto + ") -> " + cuentaDestino.getNumCuenta(), LocalDateTime.now(), c, TipoAlerta.TRANSFERENCIAS);
                c.getAlertas().encolar(a2);
            }
            
        }
        
        return "Transferencia realizada correctamente";        
    }
    
    //Todos los usuarios lo pueden usar
    public static Cola<Transferencia> getTransferenciasPorUsuario(Cuenta c){ 
        return GlobalData.transferencias.filtrar(t -> t.getIdCuentaProveniente() == c.getNumCuenta());
    }
    
    //Todos los usuarios lo pueden usar
    public static double getTotalTransferenciasPorUsuario(Cuenta c){
        double total = 0;
        for(Transferencia trans : GlobalData.transferencias.filtrar(t -> t.getIdCuentaProveniente() == c.getNumCuenta())){
            total += trans.getMonto();
        }
        return total;
    }
    
    //SOLO ADMIN y Auditor
    public static Cola<Transferencia> getTransferenciasRecientes(){ 
        return GlobalData.transferencias.filtrar(t -> t.getFecha().toLocalDate() == LocalDate.now());
    }
        
    //SOLO ADMIN y Auditor
    public static double getTotalTransferencias(){
        double total = 0;
        for(Transferencia trans : GlobalData.transferencias){
            total += trans.getMonto();
        }
        return total;
    }
    
        
}
