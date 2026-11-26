/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;
import excepciones.DatoInvalido;
import excepciones.MisionDuplicadaException;
import excepciones.MisionNoEncontrada;
import Interfaces.GestorPresupuesto;
import Interfaces.Repositorio;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import modelo.AgenciaEspacial;
import modelo.MisionEspacial;

public class ServiciosMisiones implements GestorPresupuesto{
    private static final String ARCHIVO_MISIONES = "misiones.bin";
    private static final String ARCHIVO_ALTO_PRESUPUESTO = "misiones_alto_presupuesto.txt";
    
    private final Repositorio<MisionEspacial, String> repositorio;
    private final List <AgenciaEspacial> agencias = new ArrayList<>();
    
    public ServiciosMisiones(Repositorio <MisionEspacial, String> repositorio, String rutaAgenciasJson) throws ClassNotFoundException{
        this.repositorio = repositorio;
        cargarAgenciasDesdeJson(rutaAgenciasJson);
        cargarMisiones();
    }
    
    public List <AgenciaEspacial> getAgencias(){
        return new ArrayList<>(agencias);
    }
    
    private void validarMision(MisionEspacial m) throws DatoInvalido {
        if(m == null){
            throw new DatoInvalido("La mision no puede ser nula.");
        }
        if(m.getIdMision()== null || m.getIdMision().trim().isEmpty()){
            throw new DatoInvalido("El IdMision no puede estar vacio.");
        }
        if(m.getNombre()== null || m.getNombre().trim().isEmpty()){
            throw new DatoInvalido("El nombre no puede estar vacio.");
        }
        if (m.getpresupuestoMillones()<=0){
            throw new DatoInvalido("El presupuesto debe ser mayor a 0.");
        }
        
        if(m.getanioLanzamiento()< 1900 || m.getanioLanzamiento()> 2100){
            throw new DatoInvalido("Año de lanzamiento invalido.");
        }
    }
    
    public void agregarMision(MisionEspacial m)throws MisionDuplicadaException, DatoInvalido{
        validarMision(m);
        repositorio.agregar(m);
    }
    
    public void modificarMision(MisionEspacial m)throws MisionNoEncontrada,DatoInvalido{
        validarMision(m);
        repositorio.modificar(m);
    }
    
    public MisionEspacial eliminarMision(String idMision)throws MisionNoEncontrada{
        return repositorio.eliminar(idMision);
    }
    
    public MisionEspacial buscarMision (String idMision)throws MisionNoEncontrada{
        return repositorio.buscarPorID(idMision);
    }
    
    public List <MisionEspacial> listarMisiones(){
        List <MisionEspacial> lista = repositorio.listarTodos();
        Collections.sort(lista);
        return lista;
    }
    
    public void guardarMisiones()throws IOException{
        try(ObjectOutputStream oos = newOutputStream(new FileOutputStream(ARCHIVO_MISIONES))){
            oos.writeObject(repositorio.listarTodos());
        }
    }
    
    @SuppressWarnings("unchecked")
    public void cargarMisiones() throws ClassNotFoundException{
        File archivo = new File(ARCHIVO_MISIONES);
        if(!archivo.exists()){
            return;
        }
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))){
            List <MisionEspacial> recuperadas = (List<MisionEspacial>) ois.readObject();
            repositorio.reemplazarlos(recuperadas);
        }catch(IOException | ClassNotFoundException e){
            System.err.println("Error al cargar misiones" + e.getMessage());
                }
    }
    
        
    
    public double calcularPresupuestoTotal(){
        double total = 0.0;
        for (MisionEspacial m : repositorio. listarTodos()){
            total += m.getpresupuestoMillones();
        }
        return total;
    }
    
    @Override
    public String exportarAltoPresupuesto(String rutaTxt)throws IOException{
        String destino =(rutaTxt == null || rutaTxt.isEmpty()? ARCHIVO_ALTO_PRESUPUESTO: rutaTxt);
        StringBuilder sb = new StringBuilder();
        sb.append("=== MISIONES DE ALTO PRESUPUESTO (> 100 MILLONES USD) ==/n/n");
        
        boolean hay = false;
        for (MisionEspacial m : listarMisiones()){
            if(m.getpresupuestoMillones()>100.0){
                sb.append(m.infoDetallada()).append(("/n"));
                hay = true;
            }
        }
        if (!hay){
            sb.append("No hay misiones con presupuesto superior a 100 millones. /n");
        }
        Files.writeString(Path.of(destino), sb.toString(), StandardCharsets.UTF_8);
        return destino;
    }
    
   public String leerAltoPresupuesto()throws IOException{
       String ruta = exportarAltoPresupuesto(ARCHIVO_ALTO_PRESUPUESTO);
       return Files.readString(Path.of(ruta), StandardCharsets.UTF_8);
   }
   
   private void cargarAgenciasdeJson(String rutaJson){
       agencias.clear();
       File f = new File(rutaJson);
       if(!f.exists()){
           return;
       }
       try{
           String contenido = Files.readString(f.toPath(), StandardCharsets.UTF_8);
           Matcher bloque = Pattern.compile("//([^}]*)//}").matcher(contenido);
           while (bloque .find()){
               String obj = bloque.group(1);
               int id = extraerInt(obj, "id");
               String nombre = extraerString(obj,"nombre");
               String pais = extraerString(obj,"pais");
               int anio = extraerInt(obj,"anioFundacion");
               String email = extraerString(obj,"email");
               agencias.add(new AgenciaEspacial(id,nombre,pais,anio,email));
           }
       }catch(IOException e){
           System.err.println("Error leyendo agencias.json" + e.getMessage());
       }
   }
    
   private String extraerString(String texto , String clave){
       Matcher m = Pattern.compile("\"" + clave + "\"\\s*:\\s*\"([^\"]*)\"").matcher(texto);
        return m.find() ? m.group(1) : "";
   }
   
   private int extraerInt(String texto, String clave) {
        Matcher m = Pattern.compile("\"" + clave + "\"\\s*:\\s*(\\d+)").matcher(texto);
        return m.find() ? Integer.parseInt(m.group(1)) : 0;
   }


}
    

