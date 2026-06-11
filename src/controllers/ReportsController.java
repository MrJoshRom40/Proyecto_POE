package controllers;

import globalData.GlobalData;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import models.Cuenta;
import models.Transferencia;

public class ReportsController {

    public static void export() {

        StringBuilder sb = new StringBuilder();

        sb.append("REPORTE DEL SISTEMA\n" );
        sb.append(LocalDateTime.now());
        sb.append("\n====================================================\n\n");

        sb.append("CUENTAS\n");
        sb.append("----------------------------------------------------\n");

        for (Cuenta c : GlobalData.cuentas) {
            if (c != null) {
                sb.append(c);
                sb.append("\n");
            }
        }

        sb.append("\n----------------------------------------------------\n\n");

        sb.append("TRANSFERENCIAS\n");
        sb.append("----------------------------------------------------\n");
        sb.append(GlobalData.transferencias);
        sb.append("\n\n");

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Guardar reporte");

        if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {

            File archivo = chooser.getSelectedFile();

            if (!archivo.getName().endsWith(".txt")) {
                archivo = new File(archivo.getAbsolutePath() + ".txt");
            }

            try (FileWriter writer = new FileWriter(archivo)) {

                writer.write(sb.toString());

                JOptionPane.showMessageDialog(
                        null,
                        "Reporte exportado correctamente."
                );

            } catch (IOException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Error al exportar el reporte:\n" + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
    
    public static String getReport(){
        StringBuilder sb = new StringBuilder();

        sb.append("REPORTE DEL SISTEMA\n" );
        sb.append(LocalDateTime.now());
        sb.append("\n====================================================\n\n");

        sb.append("CUENTAS\n");
        sb.append("----------------------------------------------------\n");

        for (Cuenta c : GlobalData.cuentas) {
            if (c != null) {
                sb.append(c);
                sb.append("\n");
            }
        }

        sb.append("\n----------------------------------------------------\n\n");

        sb.append("TRANSFERENCIAS\n");
        sb.append("----------------------------------------------------\n");
        sb.append(GlobalData.transferencias);
        sb.append("\n\n");
        
        return sb.toString();
    }
    
    public static LocalDate[] getFechasFiltradas() {

        Set<LocalDate> fechas = new LinkedHashSet<>();

        for (Transferencia t : GlobalData.transferencias) {
            fechas.add(t.getFecha().toLocalDate());
        }

        return fechas.toArray(new LocalDate[0]);
    }
    
    public static String getReporteFiltrado(LocalDate fecha){
       StringBuilder sb = new StringBuilder();

        sb.append("REPORTE DEL SISTEMA\n" );
        sb.append(fecha);
        sb.append("\n====================================================\n\n");
       
        sb.append("TRANSFERENCIAS\n");
        sb.append("----------------------------------------------------\n");
        sb.append(GlobalData.transferencias.filtrar(t -> t.getFecha().toLocalDate() == fecha));
        sb.append("\n\n");
        
        return sb.toString();
       
    }
}