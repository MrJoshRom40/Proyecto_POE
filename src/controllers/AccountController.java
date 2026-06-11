/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import globalData.GlobalData;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import models.Alerta;
import models.Cola;
import models.Cuenta;
import models.Logs;
import models.TipoAlerta;
import models.TipoUsuario;
import models.Usuario;

/**
 *
 * @author mr-josh-40
 */
public class AccountController {
    private static int idCounter = 0;//Contador de id unico para el usuario
    private static int size = 0;
            
    public static Cuenta[] getCuentasActivas() { //Obtener los usuarios que esten activos
        List<Cuenta> resultado = new ArrayList<>();
        for(Cuenta c : GlobalData.cuentas){
            if(c != null && c.getUsuario().isActivo())
                resultado.add(c);
        }
        
        Cuenta[] cuentasActivas = (Cuenta[]) resultado.toArray();
        return cuentasActivas;
    }
    
    public static Cuenta buscarCuenta(String usuarioABuscar){ //Validar que lo que retorne no sea nulo
        for(Cuenta u : GlobalData.cuentas){
            if(u != null && u.getUsuario().getUsuario().equals(usuarioABuscar))
                return u;
        }
        
        return null;
    }
    
    public static Cuenta loguear(String usuario, String contrasena){ //Validar que lo que retorne no sea nulo
        for(Cuenta u : GlobalData.cuentas){
            if(u != null && u.getUsuario().getUsuario().equals(usuario) && u.getUsuario().getContrasena().equals(contrasena)){
                GlobalData.logueos.encolar(new Logs(u.getUsuario().getUsuario(), LocalDateTime.now(), u.getUsuario().isActivo()));
                return u;
            }
        }
        
        return null;
    }
    
    public static void addCuenta(String usuario, String contrasena, TipoUsuario tipo){ //Añadir un usario al sistema
        Usuario u = new Usuario(idCounter, usuario, contrasena, tipo);
        Cuenta c = new Cuenta(u);
        GlobalData.cuentas[size] = c;
        idCounter++;
        size++;
    }
    
    public static void cambiarRolUsuario(Cuenta u, TipoUsuario tp) {
        if(u == null)
            return;
        
        u.getUsuario().setTipo(tp);
        
        Alerta a = new Alerta("Tu cuenta ha sido cambiada, ahora tienes el rol de " + tp.toString(), LocalDateTime.now(), u, TipoAlerta.MANEJAR_USUARIO);
        u.getAlertas().encolar(a);                
    }
    
    public static void activar_desactivarUsuario(Cuenta u){
        if(u == null)
            return;
        
        boolean isActivo = u.getUsuario().isActivo();
        
        u.getUsuario().setActivo(!isActivo);
        
        Alerta a = new Alerta(isActivo ? "Tu cuenta ha sido desactivada" : "Tu cuenta ha sido activada", LocalDateTime.now(), u, TipoAlerta.MANEJAR_USUARIO);
        u.getAlertas().encolar(a);                
    }
    
    private static int getPos(Cuenta u){
        int i = 0;
        for(Cuenta c : GlobalData.cuentas){
            if(c == u)
                return i;
            i++;
        }
        return -1;
    }
        
    public static void deleteCuenta(Cuenta u){
        int pos = getPos(u);
        for(int i = pos; i < size -1; i++)
            GlobalData.cuentas[i] = GlobalData.cuentas[i+1];
        
        GlobalData.cuentas[size -1] = null;
        size--;
    }
    
    public static Cola<Alerta> getAlertasFiltrada(Cuenta c) {

        TipoAlerta filtro;

        if (c.getUsuario().getTipo() == TipoUsuario.USUARIO) {
            filtro = GlobalData.config.getTipoUsuario();
        } else {
            filtro = GlobalData.config.getTipoAdminAuditor();
        }

        if (filtro == TipoAlerta.TODAS) {
            return c.getAlertas();
        }

        return c.getAlertas().filtrar(
            alerta -> alerta.getTipo() == filtro
        );
    }
    
    public static Cuenta[] getAdminAuditores(){
        List<Cuenta> resultado = new ArrayList<>();
        for(Cuenta c : GlobalData.cuentas){
            if(c != null && (c.getUsuario().getTipo() == TipoUsuario.ADMINISTRADOR || c.getUsuario().getTipo() == TipoUsuario.AUDITOR))
                resultado.add(c);
        }
        
        Cuenta[] cuentasActivas = (Cuenta[]) resultado.toArray();
        return cuentasActivas;
    }
}