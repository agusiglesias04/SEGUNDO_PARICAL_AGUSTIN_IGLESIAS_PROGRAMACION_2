/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;
import excepciones.DatoInvalido;
import excepciones.MisionDuplicadaException;
import excepciones.MisionNoEncontrada;
import java.util.List;

public interface Repositorio<T extends Identificable<ID>,ID> {
    void agregar(T entidad)throws MisionDuplicadaException, DatoInvalido;
    void modificar(T entidad) throws MisionNoEncontrada, DatoInvalido;
    T eliminar (ID id) throws MisionNoEncontrada;
    T buscarPorID(ID id)throws MisionNoEncontrada;
    List<T> listarTodos();
    void reemplazarlos(List<T> elementos);
}
