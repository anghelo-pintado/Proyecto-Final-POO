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
public class ListaEmpleado {
    private static ArrayList<Empleado> listaEmpleados = new ArrayList<>();
    private static Iterator<Empleado> iterador;
    
    public static int getNumeroElementos() {
        return listaEmpleados.size();
    }
    
    public static boolean estaVacio() {
        return listaEmpleados.isEmpty();
    }
       
    public static Empleado getEmpleado(int pos) {
        if(pos>=0 && pos<listaEmpleados.size())
            return listaEmpleados.get(pos);
        return null;
    }
    
    public static void agregarEmpleado(Empleado empleado) {
        if(empleado != null) {
            listaEmpleados.add(empleado);
        }
    }
    
    public static String listarContenido() {
        String contenido = "";
        int i=0;
        iterador = listaEmpleados.iterator();
        while(iterador.hasNext())
            contenido += "\nArea[" + (i++) + "]:" + iterador.next();
        return contenido;
    }   
    

    
    
    public static ArrayList<Empleado> getLista() {
        return listaEmpleados;
    }
    
    public static void limpiarLista() {
        listaEmpleados.clear();
    }
}
