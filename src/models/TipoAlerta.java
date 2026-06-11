/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package models;

/**
 *
 * @author mr-josh-40
 */
public enum TipoAlerta {
    TRANSFERENCIAS,
    MANEJAR_USUARIO,
    RECIBIR_DINERO,
    TODAS
    
    /*
    
    Administrador y Auditor:
    - Trasnferencias
    - Manejar usuario (todos los usuarios)
    - Recibir dinero
    - Todas las anteriores
    
    Usuario:
    - Cambio cuenta (cuando lo activan/desactivan y cuando le mueven el rol)
    - Recibir dinero (transferencias donde el es el remitente)
    - Todas las anteriores
    
    */
}
