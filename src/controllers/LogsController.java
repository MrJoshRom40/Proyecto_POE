/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import globalData.GlobalData;
import java.time.LocalDate;
import javax.swing.table.DefaultTableModel;
import models.Logs;

/**
 *
 * @author mr-josh-40
 */
public class LogsController {
    
    public static DefaultTableModel setLogs(){
        DefaultTableModel model = new DefaultTableModel();
        
        model.addColumn("Usuario");
        model.addColumn("Fecha y hora");
        model.addColumn("Estado");
        
        for(Logs l : GlobalData.logueos){
            if(l != null){
                model.addRow(new Object[]{
                l.getUsuario(),
                l.getFecha(),
                l.getEstado()
                });
            }
        }
        
        return model;
    }
    
    public static DefaultTableModel setLogsFiltados(LocalDate ld){
        DefaultTableModel model = new DefaultTableModel();
        
        model.addColumn("Usuario");
        model.addColumn("Fecha y hora");
        model.addColumn("Estado");
        
        for(Logs l : GlobalData.logueos.filtrar(log -> log.getFecha().toLocalDate() == ld)){
            if(l != null){
                model.addRow(new Object[]{
                l.getUsuario(),
                l.getFecha(),
                l.getEstado()
                });
            }
        }
        
        return model;       
    }
}
