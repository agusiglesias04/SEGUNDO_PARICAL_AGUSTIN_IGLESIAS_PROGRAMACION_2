/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import Interfaces.Identificable;
import java.io.Serializable;
import java.util.Objects;

public abstract class MisionEspacial implements Identificable <String> , Comparable <MisionEspacial>, Serializable {
    private static final long serialVersionUID = 1L;
    
    private final String idMision;
    private String Nombre;
    private AgenciaEspacial agencia;
    private double presupuestoMillones;
    private int anioLanzamiento;
    private String estado;
    
    public MisionEspacial(String idMision, String Nombre,AgenciaEspacial agencia, double presupuestoMillones, int anioLanzamiento, String estado){
        this.idMision = idMision;
        this.Nombre = Nombre;
        this.agencia = agencia;
        this.presupuestoMillones = presupuestoMillones;
        this.anioLanzamiento = anioLanzamiento;
        this.estado = estado;
    }
    
    @Override
    public String getId(){
        return idMision;
    }
    
    public String getIdMision(){ return idMision;}
    public String getNombre (){ return Nombre;}
    public AgenciaEspacial getAgencia(){ return agencia;}
    public double getpresupuestoMillones(){ return presupuestoMillones;}
    public int getanioLanzamiento (){ return anioLanzamiento;}
    public String getestado (){ return estado;}
    
    public void setNombre(String Nombre){this.Nombre = Nombre;}
    public void setAgencia (AgenciaEspacial agencia){this.agencia = agencia;}
    public void setpresupuestoMillones(double presupuestoMillones){this.presupuestoMillones = presupuestoMillones;}
    public void setestado(String estado){this.estado = estado;}
    
    public abstract String getTipoMision();
    
    public String infoDetallada(){
        String nombreAgencia = (agencia != null)? agencia.getNombre(): "Sin agencia.";
        return String.format(
        "[%s] Id: %s  | Nombre: %s  | Agencia %s  | Presupuesto: $%.2fM  | Año: %d  | Estado: %s ", getTipoMision(), idMision , Nombre, nombreAgencia, presupuestoMillones,anioLanzamiento, estado);
    }
    
    @Override
    public String toString(){
        return infoDetallada();
    }
    
    @Override
    public boolean equals(Object o){
        if(this == o)return true;
        if(!(o instanceof MisionEspacial)) return false;
        MisionEspacial otra = (MisionEspacial)o;
        return Objects.equals(idMision, otra.idMision);
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(idMision);
    }
}
