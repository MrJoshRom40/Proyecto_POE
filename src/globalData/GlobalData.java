/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package globalData;

import models.Cola;
import models.ConfiguracionSistema;
import models.Cuenta;
import models.Logs;
import models.Transferencia;

/**
 *
 * @author mr-josh-40
 */
public class GlobalData {
    public static Cuenta[] cuentas = new Cuenta[100];
    public static Cola<Transferencia> transferencias = new Cola<>();
    public static Cola<Logs> logueos = new Cola<>();
    public static ConfiguracionSistema config = new ConfiguracionSistema();
}
