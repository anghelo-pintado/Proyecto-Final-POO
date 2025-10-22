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
public class BLPuesto {
    private static ConcreteFactory concreteFactory = ConcreteFactory.getInstance();
    public static String escribirPuesto(int codigoP, String nombreP, int codigoArea,int maxEmpleados) {
        String mensaje = null;
        Puesto puesto;     
        if(codigoP>99999 && codigoP<1000000 && nombreP.trim().length()>0 &&codigoArea>99999 && codigoArea<1000000 && maxEmpleados>0) {
            puesto = concreteFactory.crearPuesto(codigoP, nombreP,codigoArea, maxEmpleados);
            mensaje = DALArea.escribirPuesto(puesto);
        }
        return mensaje;
    }
    
    public static String setPuesto(int posicion, int codigoP, String nombreP, int codigoArea,int maxEmpleados) {
        String mensaje = null;
        Puesto puesto;     
        if(posicion != -1) {
            if(codigoP>99999 && codigoP<1000000 && nombreP.trim().length()>0 &&codigoArea>99999 && codigoArea<1000000 && maxEmpleados>0 && maxEmpleados<ListaEmpleado.getNumeroElementos()) {
                puesto = concreteFactory.crearPuesto(codigoP, nombreP,codigoArea, maxEmpleados);
                mensaje = DALArea.setPuesto(posicion,puesto);
            } else {
                mensaje = "Los datos no son válidos";
            }
        } else {
            mensaje = "El número de registro no es válido";
        }
        return mensaje;
    }
    
    public static Puesto getPuesto(int pos) {
        Puesto puesto = null;
        if(pos != -1) {
            puesto = DALArea.getPuesto(pos);
        }
        return puesto;
    }
    
    public static ArrayList<Puesto> getContenido() {
        if(DALArea.getNumRegistros()>0) {
            return DALArea.getContenidoPuesto();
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
