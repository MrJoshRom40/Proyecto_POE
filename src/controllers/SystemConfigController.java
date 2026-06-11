/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import globalData.GlobalData;
import models.TipoAlerta;

/**
 *
 * @author mr-josh-40
 */
public class SystemConfigController {
    public static void montoMaxTransferencia(double monto){
       GlobalData.config.setMontoMaximo(monto);
    }
    
    public static void setTipoAlertas(TipoAlerta usuario, TipoAlerta admin_auditor){
        if(usuario != TipoAlerta.TRANSFERENCIAS)
            GlobalData.config.setTipoUsuario(usuario);
        GlobalData.config.setTipoAdminAuditor(admin_auditor);
    }
    
    public static void setLimitePorUsuario(int limiteAduditor, int limiteUsuario, int limiteAdministrador){
        GlobalData.config.setLimiteAdministrador(limiteAdministrador);
        GlobalData.config.setLimiteAuditor(limiteAduditor);
        GlobalData.config.setLimiteUsuario(limiteUsuario);
    }
    
    
}