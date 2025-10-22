/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
import entidades.*;
import datos.*;
import java.util.*;
import javax.swing.table.*;
/**
 *
 * @author alonz
 */
public class BLArea {
    private static ConcreteFactory concreteFactory = ConcreteFactory.getInstance();

    public static String escribirArea(int codigoA, String nombreA, int numeroEmpleados) {
        String mensaje = null;
        Area area;     
        if(codigoA>99999 && codigoA<1000000 && nombreA.trim().length()>0 && numeroEmpleados>0) {
            area = concreteFactory.crearArea(codigoA, nombreA, numeroEmpleados);
            mensaje = DALArea.escribirArea(area);
        }
        return mensaje;
    }
    
    public static String setArea(int posicion, int codigoA, String nombreA, int numeroEmpleados) {
        String mensaje = null;
        Area area;     
        if(posicion>=0 && posicion<=DALArea.getNumRegistros()) {
            if(codigoA>99999 && codigoA<1000000 && nombreA.trim().length()>0 && numeroEmpleados>0 && numeroEmpleados<ListaEmpleado.getNumeroElementos()) {
                area = concreteFactory.crearArea(codigoA, nombreA, numeroEmpleados);
                mensaje = DALArea.setArea(posicion,area);
            } else {
                mensaje = "Los datos no son válidos";
            }
        } else {
            mensaje = "El número de registro no es válido";
        }
        return mensaje;
    }
    
    public static Area getArea(int pos) {
        Area area = null;
        if(pos>=0 && pos<DALArea.getNumRegistros()) {
            area = DALArea.getArea(pos);
        }
        return area;
    }
    
    public static ArrayList<Area> getContenido() {
        if(DALArea.getNumRegistros()>0) {
            return DALArea.getContenidoArea();
        }
        return null;
    }
    
    public static int getNumRegistros() {
        return DALArea.getNumRegistros();
    }
    
    public static DefaultTableModel getLlenarTabla(int tipo) {
        if(DALArea.getNumRegistros()>0) {
            if(tipo==1 || tipo==2 || tipo==3) 
                return DALArea.getLlenarTabla(tipo);        
        }
        return null;
    }
}
