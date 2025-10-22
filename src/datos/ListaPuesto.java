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
public class ListaPuesto {
    private static ArrayList<Puesto> listaPuesto = new ArrayList<>();
    private static Iterator<Puesto> iterador;
    
    public static int getNumeroElementos() {
        return listaPuesto.size();
    }
    
    public static boolean estaVacio() {
        return listaPuesto.isEmpty();
    }
       
    public static Puesto getPuesto(int pos) {
        if(pos>=0 && pos<listaPuesto.size())
            return listaPuesto.get(pos);
        return null;
    }
    
    public static void agregarPuesto(Puesto puesto) {
        if(puesto != null) {
            listaPuesto.add(puesto);
        }
    }
    
    public static String listarContenido() {
        String contenido = "";
        int i=0;
        iterador = listaPuesto.iterator();
        while(iterador.hasNext())
            contenido += "\nPuesto[" + (i++) + "]:" + iterador.next();
        return contenido;
    }   
    
    public static void setPuestos(ArrayList<Puesto> puestos) {
        listaPuesto = puestos;
    }
    
    public static ArrayList<Puesto> getLista() {
        return listaPuesto;
    }
    
    public static void limpiarLista() {
        listaPuesto.clear();
    }

}
