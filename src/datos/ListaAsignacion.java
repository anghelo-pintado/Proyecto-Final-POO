/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;
import java.util.*;
import entidades.*;
/**
 *
 * @author alonz
 */
public class ListaAsignacion {
    private static ArrayList<Asignacion> listaAsignaciones = new ArrayList<>();
    private static Iterator<Asignacion> iterador;
    
    public static int getNumeroElementos() {
        return listaAsignaciones.size();
    }
    
    public static boolean estaVacio() {
        return listaAsignaciones.isEmpty();
    }
       
    public static Asignacion getAsignacion(int pos) {
        if(pos>=0 && pos<listaAsignaciones.size())
            return listaAsignaciones.get(pos);
        return null;
    }
    
    public static void agregarAsignacion(Asignacion asignacion) {
        if(asignacion!= null) {
            listaAsignaciones.add(asignacion);
        }
    }
    
    public static String listarContenido() {
        String contenido = "";
        int i=0;
        iterador = listaAsignaciones.iterator();
        while(iterador.hasNext())
            contenido += "\nAsignacion[" + (i++) + "]:" + iterador.next();
        return contenido;
    }   
    
    
    public static ArrayList<Asignacion> getLista() {
        return listaAsignaciones;
    }
    
    public static void limpiarLista() {
        listaAsignaciones.clear();
    }
}
