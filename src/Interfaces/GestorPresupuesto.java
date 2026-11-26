/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;
import java.io.IOException;

public interface GestorPresupuesto {
    double calcularPresupuesto();
    String exportarAltoPresupuesto(String rutaTxt)throws IOException;
}
