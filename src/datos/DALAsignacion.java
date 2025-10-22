/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;
import entidades.*;
import java.util.*;
import java.io.*;
import javax.swing.table.*;
/**
 *
 * @author alonz
 */
public class DALAsignacion {
    private static RandomAccessFile flujo;
    private static final int TAMREG = 1000;
    private static int numRegistros;
    private static String nArchivo = "asignacion.txt";
    private static ArrayList<Asignacion> listaAsignacion;
    private static DefaultTableModel modelo;
    private static String columnas1[] = {"Codigo","Nombre","Apellido","DNI"
            ,"Codigo de Area","Nombre de Area", "Codigo de Puesto","Nombre de Puesto","Fecha de Asignacion",
            "Fecha de Inicio","Fecha de Fin"};
    private static String columnas2[] = {"Nombre de Area", "Código de área", "Capacidad de empleados","Codigo de empleado",
        "Nombre de empleado", "Codigo de Puesto", "Nombre de puesto" };
    
    private static Object fila1[] = new Object[columnas1.length]; 
    private static Object fila2[] = new Object[columnas2.length]; 
    private static ConcreteFactory concreteFactory = ConcreteFactory.getInstance();
    private static Asignacion asignacion = concreteFactory.crearAsignacion();
    
    public static String crearArchivo() {
        try {
            flujo = new RandomAccessFile(nArchivo, "rw");
            numRegistros = (int)Math.ceil((double)flujo.length()/(double)TAMREG);
        } catch (IOException ex) {
            return "Problema al crear el flujo: " + ex.getMessage();
        }
        return null;
    }
    
    public static String escribirAsignacion(Asignacion asignacion) {
        String mensaje = "";
        try {
            crearArchivo();
            flujo.close();
            mensaje = setAsignacion(numRegistros, asignacion);
            if(mensaje.compareTo("ok")==0) {
                numRegistros++;
            }
        } catch(IOException ex) {
            mensaje = "Excepción: " + ex.getMessage();           
        } 
        return mensaje;        
    }
    
    public static String setAsignacion(int posicion, Asignacion asignacion) {
        String mensaje = "";
        try {
            if(asignacion.getTamaño()+4 > TAMREG) {
                mensaje = "Tamaño de registro insuficiente";
            } else {
                crearArchivo();
                flujo.seek( posicion * TAMREG);
                flujo.writeInt(asignacion.getFechaAsignacion().get(Calendar.DAY_OF_MONTH));
                flujo.writeInt(asignacion.getFechaAsignacion().get(Calendar.MONTH));
                flujo.writeInt(asignacion.getFechaAsignacion().get(Calendar.YEAR));
                flujo.writeInt(asignacion.getFechaInicio().get(Calendar.DAY_OF_MONTH));
                flujo.writeInt(asignacion.getFechaInicio().get(Calendar.MONTH));
                flujo.writeInt(asignacion.getFechaInicio().get(Calendar.YEAR));
                flujo.writeInt(asignacion.getFechaFin().get(Calendar.DAY_OF_MONTH));
                flujo.writeInt(asignacion.getFechaFin().get(Calendar.MONTH));
                flujo.writeInt(asignacion.getFechaFin().get(Calendar.YEAR));
                flujo.writeInt(asignacion.getEmpleado().getFechaInicio().get(Calendar.DAY_OF_MONTH));
                flujo.writeInt(asignacion.getEmpleado().getFechaInicio().get(Calendar.MONTH));
                flujo.writeInt(asignacion.getEmpleado().getFechaInicio().get(Calendar.YEAR));
                flujo.writeUTF(asignacion.getEmpleado().getNombre());
                flujo.writeUTF(asignacion.getEmpleado().getProfesion());
                flujo.writeUTF(asignacion.getEmpleado().getDni());
                flujo.writeUTF(asignacion.getEmpleado().getApellido());
                flujo.writeUTF(asignacion.getPuesto().getNombreP());
                flujo.writeUTF(asignacion.getArea().getNombreA());
                flujo.writeInt(asignacion.getEmpleado().getCodigo());
                flujo.writeInt(asignacion.getArea().getCodigoA());
                flujo.writeInt(asignacion.getArea().getNumeroEmpleados());
                flujo.writeInt(asignacion.getPuesto().getCodigoP());
                flujo.writeInt(asignacion.getPuesto().getCodigoArea());
                flujo.writeInt(asignacion.getPuesto().getMaxEmpleados());
                mensaje = "ok";
            }
        } catch(IOException ex) {
            mensaje = "Excepción: " + ex.getMessage();
        } finally {
            try {
                flujo.close();
            } catch(IOException ex) {
                mensaje = "El flujo ya estaba cerrado: " + ex.getMessage();
            }
        }
        return mensaje;
    }
    
    public static Asignacion getAsignacion(int pos) {
        String nombreEmpleado, profesionEmpleado, dniEmpleado, apellidoEmpleado, nombrePuestoEmpleado, nombreAreaEmpleado;
        int diaA, mesA, añoA,diaIA, mesIA, añoIA, diaFA, mesFA, añoFA, diaI, mesI, añoI,
            codigoEmpleado, codigoAreaEmpleado, numeroEmpleadosArea, codigoPuestoEmpleado, codigoAreaPuestoEmpleado, numeroPuestoMax;
        GregorianCalendar fechaAsignacion,fechaInicio, fechaFin, fechaIngreso;
        Asignacion asignacion = null;
        Empleado empleado = null;
        Area area = null;
        Puesto puesto = null;
        try {
            crearArchivo();
            flujo.seek(pos * TAMREG);
            diaA = flujo.readInt();
            mesA = flujo.readInt();
            añoA = flujo.readInt();
            diaIA = flujo.readInt();
            mesIA = flujo.readInt();
            añoIA = flujo.readInt();
            diaFA = flujo.readInt();
            mesFA = flujo.readInt();
            añoFA = flujo.readInt();
            diaI = flujo.readInt();
            mesI = flujo.readInt();
            añoI = flujo.readInt();
            nombreEmpleado = flujo.readUTF();
            profesionEmpleado = flujo.readUTF();
            dniEmpleado = flujo.readUTF();
            apellidoEmpleado = flujo.readUTF();
            nombrePuestoEmpleado = flujo.readUTF();
            nombreAreaEmpleado = flujo.readUTF();
            codigoEmpleado = flujo.readInt();
            codigoAreaEmpleado = flujo.readInt();
            numeroEmpleadosArea = flujo.readInt();
            codigoPuestoEmpleado = flujo.readInt();
            codigoAreaPuestoEmpleado = flujo.readInt();
            numeroPuestoMax = flujo.readInt();
            fechaIngreso = new GregorianCalendar(añoI, mesI, diaI);
            fechaAsignacion = new GregorianCalendar(añoA, mesA, diaA);
            fechaInicio = new GregorianCalendar(añoIA, mesIA, diaIA);
            fechaFin = new GregorianCalendar(añoFA, mesFA, diaFA);
            empleado = concreteFactory.crearEmpleado(dniEmpleado,nombreEmpleado,apellidoEmpleado,codigoEmpleado,profesionEmpleado,fechaIngreso);
            area = concreteFactory.crearArea(codigoAreaEmpleado,nombreAreaEmpleado,numeroEmpleadosArea);
            puesto = concreteFactory.crearPuesto(codigoPuestoEmpleado,nombrePuestoEmpleado,codigoAreaPuestoEmpleado,numeroPuestoMax);
            asignacion = concreteFactory.crearAsignacion(fechaAsignacion, fechaInicio, fechaFin,empleado,area,puesto);           
        } catch(IOException ex) {
            System.out.println("Problema de E/S: " + ex.getMessage());
        } finally {
            try {
                flujo.close();
            } catch(IOException ex) {
                System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
            }
        }
        return asignacion;
    }
    
    public static ArrayList<Asignacion> getContenido() {
        try {
            crearArchivo();
            ListaAsignacion.limpiarLista();
            for(int i=0; i<numRegistros; i++) 
                ListaAsignacion.agregarAsignacion(getAsignacion(i));            
        } catch(Exception ex) {
            System.out.println("Problema de E/S: " + ex.getMessage());
        } finally {
            try {
                flujo.close();
            } catch(IOException ex) {
                System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
            }
        }
        return ListaAsignacion.getLista();
    }
    
    public static ArrayList<Asignacion> getContenidoE(int codigoEmpleado) {
    try {
        crearArchivo();
        ListaAsignacion.limpiarLista();
        for (int i = 0; i < numRegistros; i++) {
            Asignacion asignacion = getAsignacion(i);
            if (asignacion.getEmpleado().getCodigo() == codigoEmpleado) {
                ListaAsignacion.agregarAsignacion(asignacion);
            }
        }
    } catch (Exception ex) {
        System.out.println("Problema de E/S: " + ex.getMessage());
    } finally {
        try {
            flujo.close();
        } catch (IOException ex) {
            System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
        }
    }

    return ListaAsignacion.getLista();
}
    
    public static ArrayList<Asignacion> getContenidoA(int codigoArea) {
    try {
        crearArchivo();
        ListaAsignacion.limpiarLista();
        for (int i = 0; i < numRegistros; i++) {
            Asignacion asignacion = getAsignacion(i);
            if (asignacion.getArea().getCodigoA() == codigoArea) {
                ListaAsignacion.agregarAsignacion(asignacion);
            }
        }
    } catch (Exception ex) {
        System.out.println("Problema de E/S: " + ex.getMessage());
    } finally {
        try {
            flujo.close();
        } catch (IOException ex) {
            System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
        }
    }

    return ListaAsignacion.getLista();
}
    
    public static int getPosicionPorCodigo(int codigo) {
    try {
        crearArchivo();
        for (int i = 0; i < numRegistros; i++) {
            Asignacion asignacion = getAsignacion(i);
            if (asignacion.getEmpleado().getCodigo() == codigo) {
                return i; 
            }
        }
    } catch (Exception ex) {
        System.out.println("Problema de E/S: " + ex.getMessage());
    } finally {
        try {
            flujo.close();
        } catch (IOException ex) {
            System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
        }
    }
    return -1;
}
    
    public static int getNumRegistros() {
        try {
            crearArchivo();
            flujo.close();
        } catch(IOException ex) {
        } 
        return numRegistros;
    }        
    
    public static DefaultTableModel llenarTabla(ArrayList<Asignacion> lista) {
        modelo = new DefaultTableModel();
        modelo.setColumnIdentifiers(columnas1);
        for(int i=0; i<lista.size(); i++) {
            asignacion = lista.get(i);
            if(asignacion instanceof Asignacion) {
                asignacion = (Asignacion)asignacion;
                fila1[0] = asignacion.getEmpleado().getCodigo();
                fila1[1] = asignacion.getEmpleado().getNombre();
                fila1[2] = asignacion.getEmpleado().getApellido();
                fila1[3] = asignacion.getEmpleado().getDni();
                fila1[4] = asignacion.getArea().getCodigoA();
                fila1[5] = asignacion.getArea().getNombreA();
                fila1[6] = asignacion.getPuesto().getCodigoP();
                fila1[7] = asignacion.getPuesto().getNombreP();
                fila1[8] = asignacion.getFechaAsignacionCorta();
                fila1[9] = asignacion.getFechaInicioCorta();
                fila1[10] = asignacion.getFechaFinCorta();
                modelo.addRow(fila1);
            }
        }
        return modelo;
    }
    
    public static DefaultTableModel llenarTabla2(ArrayList<Asignacion> lista) {
        modelo = new DefaultTableModel();
        modelo.setColumnIdentifiers(columnas2);
        for(int i=0; i<lista.size(); i++) {
            asignacion = lista.get(i);
            if(asignacion instanceof Asignacion) {
                asignacion = (Asignacion)asignacion;
                fila2[0] = asignacion.getArea().getCodigoA();
                fila2[1] = asignacion.getArea().getNombreA();
                fila2[2] = asignacion.getArea().getNumeroEmpleados();
                fila2[3] = asignacion.getEmpleado().getCodigo();
                fila2[4] = asignacion.getEmpleado().getApellido();
                fila2[5] = asignacion.getPuesto().getCodigoP();
                fila2[6] = asignacion.getPuesto().getNombreP();
                modelo.addRow(fila2);
            }
        }
        return modelo;
    }
    
    public static DefaultTableModel getLlenarTabla(int tipo) {
        switch(tipo) {
            case 1: 
                listaAsignacion = getContenido();
                break;
        }
        return llenarTabla(listaAsignacion);
    }
}
