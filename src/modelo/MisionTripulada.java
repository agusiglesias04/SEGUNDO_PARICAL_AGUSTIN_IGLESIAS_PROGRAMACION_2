/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


public class MisionTripulada extends MisionEspacial {
    private static final long serialVersionUID = 1L;
    private int cantidadTripulantes;
    
    public MisionTripulada (String idMision, String Nombre, AgenciaEspacial agencia, double presupuestoMillones, int anioLanzamiento, String estado, int cantidadTripulantes){
        super(idMision, Nombre, agencia, presupuestoMillones, anioLanzamiento, estado);
        this.cantidadTripulantes = cantidadTripulantes;
    }
    
    public int gencantidadTripulantes(){return cantidadTripulantes;}
    public void setcantidadTripulantes(int cantidadTripulantes){this.cantidadTripulantes = cantidadTripulantes;}
    
    @Override
    public String getTipoMision(){
        return "Tripulada (" + cantidadTripulantes + "trip.)";
    }
}
