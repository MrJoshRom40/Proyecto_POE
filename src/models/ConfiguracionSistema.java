/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author mr-josh-40
 */
public class ConfiguracionSistema {
    private double montoMaximo;
    
    private int limiteAdministrador;
    private int limiteUsuario;
    private int limiteAuditor;
    
    private TipoAlerta tipoAlertaAdminAuditor;
    private TipoAlerta tipoAlertaUsuario;
    
    public ConfiguracionSistema() {
        this.montoMaximo = 500000;
        this.limiteAdministrador = this.limiteAuditor = this.limiteUsuario = 20;
        this.tipoAlertaAdminAuditor = TipoAlerta.TODAS;
        this.tipoAlertaUsuario = TipoAlerta.TODAS;
    }
    
    public double getMontoMaximo() {
        return montoMaximo;
    }

    public void setMontoMaximo(double montoMaximo) {
        this.montoMaximo = montoMaximo;
    }

    public int getLimiteAdministrador() {
        return limiteAdministrador;
    }

    public void setLimiteAdministrador(int limiteAdministrador) {
        this.limiteAdministrador = limiteAdministrador;
    }

    public int getLimiteUsuario() {
        return limiteUsuario;
    }

    public void setLimiteUsuario(int limiteUsuario) {
        this.limiteUsuario = limiteUsuario;
    }

    public int getLimiteAuditor() {
        return limiteAuditor;
    }

    public void setLimiteAuditor(int limiteAuditor) {
        this.limiteAuditor = limiteAuditor;
    }

    public TipoAlerta getTipoAdminAuditor() {
        return tipoAlertaAdminAuditor;
    }

    public void setTipoAdminAuditor(TipoAlerta tipoAdminAuditor) {
        this.tipoAlertaAdminAuditor = tipoAdminAuditor;
    }

    public TipoAlerta getTipoUsuario() {
        return tipoAlertaUsuario;
    }

    public void setTipoUsuario(TipoAlerta tipoUsuario) {
        this.tipoAlertaUsuario = tipoUsuario;
    } 
}
