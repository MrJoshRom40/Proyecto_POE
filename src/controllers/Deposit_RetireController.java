/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.time.LocalDateTime;
import models.Alerta;
import models.Cuenta;
import models.Deposito_Retiro;
import models.TipoAlerta;

/**
 *
 * @author mr-josh-40
 */
public class Deposit_RetireController {
    public static String depositar(Cuenta c, double monto){
        if(!c.getUsuario().isActivo())
            return "Tu cuenta esta inactiva, no puedes depositarte";
        
        if(monto <= 0)
            return "Monto invalido";
        
        c.depositar(monto);
        Deposito_Retiro d = new Deposito_Retiro(monto, c.getSaldo(), LocalDateTime.now());
        c.getDepositos().encolar(d);
        
        for(Cuenta cu : AccountController.getAdminAuditores()){
            Alerta a = new Alerta(c.getNumCuenta() + " (Dep. $" + monto + ")", LocalDateTime.now(), cu, TipoAlerta.TRANSFERENCIAS);
            cu.getAlertas().encolar(a);
        }
        return "Deposito realizado correctamente";
    }
    
    public static double getTotalDepositos(Cuenta c){
        double total = 0;
        for(Deposito_Retiro d : c.getDepositos()){
            total += d.getMonto();
        }
        return total;
    }
    
    public static String retirar(Cuenta c, double monto){
        if(!c.getUsuario().isActivo())
            return "Tu cuenta esta inactiva, no puedes retirar";
        
        if(monto <= 0)
            return "Monto invalido";
        
        if(monto > c.getSaldo())
            return "Saldo insuficiente";
        
        c.retirar(monto);
        Deposito_Retiro d = new Deposito_Retiro(monto, c.getSaldo(), LocalDateTime.now());
        c.getRetiros().encolar(d);
        
        for(Cuenta cu : AccountController.getAdminAuditores()){
            Alerta a = new Alerta(c.getNumCuenta() + " (Ret. $" + monto + ")", LocalDateTime.now(), cu, TipoAlerta.TRANSFERENCIAS);
            cu.getAlertas().encolar(a);
        }
        return "Retiro realizado correctamente";
    }
    
    public static double getTotalRetiros(Cuenta c){
        double total = 0;
        for(Deposito_Retiro d : c.getRetiros()){
            total += d.getMonto();
        }
        return total;
    }
}
