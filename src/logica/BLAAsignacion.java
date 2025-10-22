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
public class BLAAsignacion {
    private static ConcreteFactory concreteFactory = ConcreteFactory.getInstance();

    /*private static boolean validarFecha(int dia, int mes, int año) {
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
    }*/
    public static boolean validarFechas(int diaA, int mesA,int añoA,int diaI, int mesI,int añoI) {
        GregorianCalendar fechaAsignacion = new GregorianCalendar (añoA,mesA,diaA);
        GregorianCalendar fechaIngreso = new GregorianCalendar (añoI,mesI,diaI);
        if (fechaAsignacion.before(fechaIngreso)) {
            return false;
            
        }
        return true;
    }
    
    public static String escribirAsignacion(int diaA, int mesA, int añoA, int diaIA, int mesIA,
            int añoIA,int diaFA, int mesFA, int añoFA, int diaI, int mesI, int añoI,
            String nombreEmpleado, String profesionEmpleado, String dniEmpleado, 
            String apellidoEmpleado, String nombrePuestoEmpleado, String nombreAreaEmpleado,
            int codigoEmpleado, int codigoAreaEmpleado, int numeroEmpleadosArea, int codigoPuestoEmpleado, 
            int codigoAreaPuestoEmpleado, int numeroPuestoMax ) {
        String mensaje = null;
        
        Area area;
        Puesto puesto;
        Empleado empleado;
        Asignacion asignacion;     
        boolean validaA;
        validaA = validarFechas(diaA, mesA, añoA,diaI, mesI, añoI);
        
        if(nombreEmpleado.trim().length()>0 && profesionEmpleado.trim().length()>0 && dniEmpleado.trim().length()>0 
                && apellidoEmpleado.trim().length()>0 && nombrePuestoEmpleado.trim().length()>0 && nombreAreaEmpleado.trim().length()>0
                && codigoEmpleado>99999 && codigoEmpleado<1000000 && codigoAreaEmpleado>99999 
                && codigoAreaEmpleado<1000000 && numeroEmpleadosArea>0 && codigoPuestoEmpleado>99999 
                && codigoPuestoEmpleado<1000000 && codigoAreaPuestoEmpleado>99999 && codigoAreaPuestoEmpleado<1000000 
                && numeroPuestoMax>0 && validaA ) {
            empleado = concreteFactory.crearEmpleado(dniEmpleado,nombreEmpleado,apellidoEmpleado,codigoEmpleado,profesionEmpleado, new GregorianCalendar(añoI, mesI, diaI));
            area = concreteFactory.crearArea(codigoAreaEmpleado,nombreAreaEmpleado,numeroEmpleadosArea);
            puesto = concreteFactory.crearPuesto(codigoPuestoEmpleado,nombrePuestoEmpleado,codigoAreaPuestoEmpleado,numeroPuestoMax);
            asignacion = concreteFactory.crearAsignacion(new GregorianCalendar(añoA, mesA, diaA),new GregorianCalendar(añoIA, mesIA, diaIA),
                        new GregorianCalendar(añoFA, mesFA, diaFA),empleado,area,puesto);
            mensaje = DALAsignacion.escribirAsignacion(asignacion);
        } else{
             
        }
        return mensaje;
    }
    
    public static String setAsignacion(int posicion,int diaA, int mesA, int añoA, int diaIA, int mesIA,
            int añoIA,int diaFA, int mesFA, int añoFA, int diaI, int mesI, int añoI,
            String nombreEmpleado, String profesionEmpleado, String dniEmpleado, 
            String apellidoEmpleado, String nombrePuestoEmpleado, String nombreAreaEmpleado,
            int codigoEmpleado, int codigoAreaEmpleado, int numeroEmpleadosArea, int codigoPuestoEmpleado, 
            int codigoAreaPuestoEmpleado, int numeroPuestoMax) {
        String mensaje = null;
        Area area;
        Puesto puesto;
        Empleado empleado;
        Asignacion asignacion;     
        /*boolean validaA, validaIA, validaFA, validaI;
        validaA = validarFecha(diaA, mesA, añoA);
        validaIA = validarFecha(diaIA, mesIA, añoIA);
        validaFA = validarFecha(diaFA, mesFA, añoFA);
        validaI = validarFecha(diaI, mesI, añoI);*/
        if(posicion>=0 && posicion<=DALAsignacion.getNumRegistros()) {
            if(nombreEmpleado.trim().length()>0 && profesionEmpleado.trim().length()>0 && dniEmpleado.trim().length()>0 
                && apellidoEmpleado.trim().length()>0 && nombrePuestoEmpleado.trim().length()>0 && nombreAreaEmpleado.trim().length()>0
                && codigoEmpleado>99999 && codigoEmpleado<1000000 && codigoAreaEmpleado>99999 
                && codigoAreaEmpleado<1000000 && numeroEmpleadosArea>0 && codigoPuestoEmpleado>99999 
                && codigoPuestoEmpleado<1000000 && codigoAreaPuestoEmpleado>99999 && codigoAreaPuestoEmpleado<1000000 
                && numeroPuestoMax>0 /*&& validaA && validaIA && validaFA && validaI*/) {
                empleado = concreteFactory.crearEmpleado(dniEmpleado,nombreEmpleado,apellidoEmpleado,codigoEmpleado,profesionEmpleado, new GregorianCalendar(añoI, mesI-1, diaI));
                area = concreteFactory.crearArea(codigoAreaEmpleado,nombreAreaEmpleado,numeroEmpleadosArea);
                puesto = concreteFactory.crearPuesto(codigoPuestoEmpleado,nombrePuestoEmpleado,codigoAreaPuestoEmpleado,numeroPuestoMax);
                asignacion = concreteFactory.crearAsignacion(new GregorianCalendar(añoA, mesA-1, diaA),new GregorianCalendar(añoIA, mesIA-1, diaIA),
                        new GregorianCalendar(añoFA, mesFA-1, diaFA),empleado,area,puesto);
                mensaje = DALAsignacion.setAsignacion(posicion,asignacion);
            } else {
                mensaje = "Los datos no son válidos";
            }
        } else {
            mensaje = "El número de registro no es válido";
        }
        return mensaje;
    }
    
    public static Asignacion getAsignacion(int pos) {
        Asignacion asignacion = null;
        if(pos>=0 && pos<DALAsignacion.getNumRegistros()) {
            asignacion = DALAsignacion.getAsignacion(pos);
        }
        return asignacion;
    }
    
    public static ArrayList<Asignacion> getContenido() {
        if(DALAsignacion.getNumRegistros()>0) {
            return DALAsignacion.getContenido();
        }
        return null;
    }
    
    public static ArrayList<Asignacion> getContenidoE(int codigo) {
        if(DALAsignacion.getNumRegistros()>0) {
            return DALAsignacion.getContenidoE(codigo);
        }
        return null;
    }
    
    public static ArrayList<Asignacion> getContenidoA(int codigo) {
        if(DALAsignacion.getNumRegistros()>0) {
            return DALAsignacion.getContenidoA(codigo);
        }
        return null;
    }
    
    public static int getNumRegistros() {
        return DALAsignacion.getNumRegistros();
    }
    
    public static DefaultTableModel getLlenarTabla(int tipo) {
        if(DALEmpleado.getNumRegistros()>0) {
            if(tipo==1 || tipo==2 || tipo==3) 
                return DALAsignacion.getLlenarTabla(tipo);        
        }
        return null;
    }  
}
