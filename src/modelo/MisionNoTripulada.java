/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


public class MisionNoTripulada extends MisionEspacial{
    private static final long serialVersionUID = 1L;
    private String cargaUtil;
    
    public MisionNoTripulada(String idMision, String Nombre, AgenciaEspacial agencia, double presupuestoMillones, int anioLanzamiento, String estado, String cargaUtil){
        super(idMision, Nombre, agencia, presupuestoMillones, anioLanzamiento, estado);
        this.cargaUtil = cargaUtil;
    }
    
    public String getcargaUtil(){return cargaUtil;}
    public void setcargaUtil(String cargaUtil){this.cargaUtil = cargaUtil;}
    
    @Override
    public String getTipoMision(){
        return "No tripulada (" + cargaUtil + ")";
    }
    
}
