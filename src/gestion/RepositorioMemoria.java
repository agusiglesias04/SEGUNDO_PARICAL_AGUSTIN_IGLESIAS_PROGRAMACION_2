/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;
import excepciones.DatoInvalido;
import excepciones.MisionDuplicadaException;
import excepciones.MisionNoEncontrada;
import Interfaces.Identificable;
import Interfaces.Repositorio;
import java.util.ArrayList;
import java.util.List;

public class RepositorioMemoria <T extends Identificable <ID>, ID> implements Repositorio <T, ID> {
    private final List <T> elementos = new ArrayList <>();
    
    @Override
    public void agregar (T entidad) throws MisionDuplicadaException, DatoInvalido {
        if (entidad == null|| entidad.getId()== null){
            throw new DatoInvalido("La entidad o su ID no pueden ser nulos.");
        }
        for(T actual : elementos){
            if(actual.getId().equals(entidad.getId())){
                throw new MisionDuplicadaException("Ya existe un registro con ese ID:" + entidad.getId());
            }
        }
        elementos.add(entidad);
    }
        @Override
        public void modificar(T entidad)throws MisionNoEncontrada, DatoInvalido{
        if(entidad == null || entidad.getId()== null){
            throw new DatoInvalido("La entidad o su ID no pueden ser nulos.");
        }
        for(int i= 0; i< elementos.size(); i++){
            if(elementos.get(i).getId().equals(entidad.getId())){
                elementos.set(i, entidad);
                return;
            }
        }
        throw new MisionNoEncontrada("No se encontro registro con ese ID:" + entidad.getId());
    }
        
        
       public T buscarPorId(ID id)throws MisionNoEncontrada{
           for(T actual : elementos){
               if(actual.getId().equals(id)){
                   return actual;
               }
           }
        return null;
       }
        
       @Override
       public T eliminar (ID id)throws MisionNoEncontrada{
           T encontrada = buscarPorId(id);
           elementos.remove(encontrada);
           return encontrada;
       }
       
        @Override
        public List <T> listarTodos(){
            return new ArrayList<> (elementos);
        }
        
      
        public void reemplazarTodos(List <T> nuevosElementos){
            elementos.clear();
            if(nuevosElementos != null){
                elementos.addAll(nuevosElementos);
            }
        }
    }

