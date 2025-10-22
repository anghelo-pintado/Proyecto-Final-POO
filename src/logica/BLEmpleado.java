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
public class BLEmpleado {
    private static ConcreteFactory concreteFactory = ConcreteFactory.getInstance();
    
    private static boolean validarFecha(int dia, int mes, int año) {
        boolean diaValido = false, mesValido = false, añoValido = false;
        int diasPorMes[] = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if(año > 1000) 
            añoValido = true;
        if(mes>=1 && mes <=12) 
            mesValido = true;
        if(mes != 2 && mesValido && añoValido) {
            if(dia>=1 && dia<=diasPorMes[mes]) 
                diaValido = true;
        } else {
            if ((año % 4 == 0) && ((año % 100 != 0) || (año % 400 == 0))) {
                if(dia>=1 && dia<=29)
                    diaValido = true;
            } else {
                if(dia>=1 && dia<=diasPorMes[mes]) 
                    diaValido = true;
            }
        }
        return diaValido && mesValido && añoValido;
    }
    
    public static boolean validarDNI(String dni) {
        if (dni != null && dni.matches("\\d{8}")) {
            return true;
        } else {
            return false;
        }
    }
    
    public static String escribirEmpleado(String dni, String nombre, String apellido, 
            int codigo, String profesion, int diaI, int mesI, int añoI) {
        String mensaje = null;
        Empleado empleado;     
        boolean validaI, validaDni;
        validaI = validarFecha(diaI, mesI, añoI);
        validaDni = validarDNI(dni);
        if(nombre.trim().length()>0 && dni.trim().length()>0 && apellido.trim().length()>0 && codigo>99999 && codigo<1000000 
                && profesion.trim().length()>0 && validaI && validaDni) {
            empleado = concreteFactory.crearEmpleado(dni, nombre, apellido, codigo,profesion, 
                    new GregorianCalendar(añoI, mesI, diaI));
            mensaje = DALEmpleado.escribirEmpleado(empleado);
        }
        return mensaje;
    }
    
    public static String setEmpleado(int posicion, String dni, String nombre, String apellido,int codigo
            , String profesion, int diaI, int mesI, int añoI) {
        String mensaje = null;
        Empleado empleado;     
        boolean validaI, validaDni;
        validaI = validarFecha(diaI, mesI, añoI);
        validaDni = validarDNI(dni);
        if(posicion>=0 && posicion<=DALEmpleado.getNumRegistros()) {
            if(nombre.trim().length()>0 && dni.trim().length()>0 && dni.trim().length() <= 8&& apellido.trim().length()>0 
                && codigo>99999 && codigo<1000000 && profesion.trim().length()>0 && validaI && validaDni) {
                empleado = concreteFactory.crearEmpleado(dni, nombre, apellido, codigo,profesion, 
                           new GregorianCalendar(añoI, mesI-1, diaI));
                mensaje = DALEmpleado.setEmpleado(posicion,empleado);
            } else {
                mensaje = "Los datos no son válidos";
            }
        } else {
            mensaje = "El número de registro no es válido";
        }
        return mensaje;
    }
    
    public static Empleado getEmpleado(int pos) {
        Empleado empleado = null;
        if(pos>=0 && pos<DALEmpleado.getNumRegistros()) {
            empleado = DALEmpleado.getEmpleado(pos);
        }
        return empleado;
    }
    
    public static ArrayList<Empleado> getContenido() {
        if(DALEmpleado.getNumRegistros()>0) {
            return DALEmpleado.getContenido();
        }
        return null;
    }
    
    public static int getNumRegistros() {
        return DALEmpleado.getNumRegistros();
    }
    
    public static DefaultTableModel getLlenarTabla(int tipo) {
        if(DALEmpleado.getNumRegistros()>0) {
            if(tipo==1 || tipo==2 || tipo==3) 
                return DALEmpleado.getLlenarTabla(tipo);        
        }
        return null;
    }
}
