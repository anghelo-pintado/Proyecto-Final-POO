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
public class ListaArea {
    private static ArrayList<Area> listaAreas = new ArrayList<>();
    private static Iterator<Area> iterador;
    
    public static int getNumeroElementos() {
        return listaAreas.size();
    }
    
    public static boolean estaVacio() {
        return listaAreas.isEmpty();
    }
       
    public static Area getArea(int pos) {
        if(pos>=0 && pos<listaAreas.size())
            return listaAreas.get(pos);
        return null;
    }
    
    public static Area getAreaPorCodigo(int codigoArea) {
        for (Area area : listaAreas) {
            if (area.getCodigoA() == codigoArea) {
                return area;
            }
        }
        return null;  
    }
    
    public static void agregarArea(Area area) {
        if(area != null) {
            listaAreas.add(area);
        }
    }
    
    public static String listarContenido() {
        String contenido = "";
        int i=0;
        iterador = listaAreas.iterator();
        while(iterador.hasNext())
            contenido += "\nArea[" + (i++) + "]:" + iterador.next();
        return contenido;
    }   
    
    public static void ordenarPorNombre() {
        Collections.sort(listaAreas);
    }
    
    public static void setLista(ArrayList<Area> lista) {
        listaAreas = lista;
    }
    
    public static ArrayList<Area> getLista() {
        return listaAreas;
    }
    
    public static void limpiarLista() {
        listaAreas.clear();
    }
}
