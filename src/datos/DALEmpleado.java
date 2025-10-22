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
public class DALEmpleado {
    private static RandomAccessFile flujo;
    private static final int TAMREG = 400;
    private static int numRegistros;
    private static String nArchivo = "empleado.txt";
    private static ArrayList<Empleado> listaEmpleado;
    private static DefaultTableModel modelo;
    private static String columnas[] = {"Codigo","Nombre","Apellido","DNI","Profesion",
        "Fecha de Inicio"};
    private static Object fila[] = new Object[columnas.length]; 
    private static ConcreteFactory concreteFactory = ConcreteFactory.getInstance();
    private static Persona persona;
    private static Empleado empleado = concreteFactory.crearEmpleado();
    
  
    public static String crearArchivo() {
        try {
            flujo = new RandomAccessFile(nArchivo, "rw");
            numRegistros = (int)Math.ceil((double)flujo.length()/(double)TAMREG);
        } catch (IOException ex) {
            return "Problema al crear el flujo: " + ex.getMessage();
        }
        return null;
    }
    
    public static boolean validarCodigoEmpleado(int codigoEmpleado) {
        ArrayList<Empleado> listaEmpleados = getContenido();
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getCodigo() == codigoEmpleado) {
                return false;
            }
        }
        return true; 
    }
    
    public static boolean validarDniEmpleado(String dniEmpleado) {
        ArrayList<Empleado> listaEmpleados = getContenido();
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getDni().equals(dniEmpleado)) {
                return false;
            }
        }
        return true; 
    }
    
    public static Empleado empleadoPorCodigo(int codigoEmpleado) {
        ArrayList<Empleado> listaEmpleados = getContenido();
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getCodigo() == codigoEmpleado) {
                return empleado;
            }
        }
        return null; 
    }
    public static boolean ExistenciaCodigoEmpleado(int codigoEmpleado) {
        ArrayList<Empleado> listaEmpleados = getContenido();
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getCodigo() == codigoEmpleado) {
                return true;
            }
        }
        return false; 
    }
    
    public static String escribirEmpleado(Empleado empleado) {
        String mensaje = "";
        try {
            crearArchivo();
            flujo.close();
            mensaje = setEmpleado(numRegistros, empleado);
            if(mensaje.compareTo("ok")==0) {
                numRegistros++;
            }
        } catch(IOException ex) {
            mensaje = "Excepción: " + ex.getMessage();           
        } 
        return mensaje;        
    }
    
    public static String setEmpleado(int posicion, Empleado empleado) {
        String mensaje = "";
        try {
            if(empleado.getTamaño()+4 > TAMREG) {
                mensaje = "Tamaño de registro insuficiente";
            } else {
                crearArchivo();
                flujo.seek( posicion * TAMREG);
                flujo.writeUTF(empleado.getDni());
                flujo.writeUTF(empleado.getNombre());
                flujo.writeUTF(empleado.getApellido());
                flujo.writeInt(empleado.getCodigo());
                flujo.writeUTF(empleado.getProfesion());
                flujo.writeInt(empleado.getFechaInicio().get(Calendar.DAY_OF_MONTH));
                flujo.writeInt(empleado.getFechaInicio().get(Calendar.MONTH));
                flujo.writeInt(empleado.getFechaInicio().get(Calendar.YEAR));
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
    
    public static Empleado getEmpleado(int pos) {
        String dni,nombre,apellido, profesion;
        int diaI, mesI, añoI, codigo;
        GregorianCalendar fechaInicio;
        Empleado empleado = null;
        try {
            crearArchivo();
            flujo.seek(pos * TAMREG);
            dni = flujo.readUTF();
            nombre = flujo.readUTF();
            apellido = flujo.readUTF();
            codigo = flujo.readInt();
            profesion = flujo.readUTF();
            diaI = flujo.readInt();
            mesI = flujo.readInt();
            añoI = flujo.readInt();
            fechaInicio = new GregorianCalendar(añoI, mesI+1, diaI);
            empleado = concreteFactory.crearEmpleado(dni, nombre, apellido, codigo,profesion, fechaInicio);           
        } catch(IOException ex) {
            System.out.println("Problema de E/S: " + ex.getMessage());
        } finally {
            try {
                flujo.close();
            } catch(IOException ex) {
                System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
            }
        }
        return empleado;
    }
    
    public static Empleado getEmpleadoPorCodigo(int codigoEmpleado) {
    try {
        crearArchivo();
        for (int i = 0; i < numRegistros; i++) {
            flujo.seek(i * TAMREG);
            int codigo = flujo.readInt();
            if (codigo == codigoEmpleado) {
                String dni= flujo.readUTF();
                String nombre = flujo.readUTF();
                String apellido = flujo.readUTF();
                String profesion = flujo.readUTF();
                int diaI = flujo.readInt();
                int mesI = flujo.readInt();
                int añoI = flujo.readInt();
                GregorianCalendar fechaInicio = new GregorianCalendar(añoI, mesI + 1, diaI);     
                Empleado empleado = concreteFactory.crearEmpleado(dni, nombre, apellido, codigo,profesion, fechaInicio);
                return empleado;
            }
        }
    } catch (IOException ex) {
        System.out.println("Problema de E/S: " + ex.getMessage());
    } finally {
        try {
            flujo.close();
        } catch (IOException ex) {
            System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
        }
    }
    return null;
}
    
    public static boolean getEmpleadoPorCodigoB(int codigoEmpleado) {
        try {
            crearArchivo();
            for (int i = 0; i < numRegistros; i++) {
                flujo.seek(i * TAMREG);
                int codigo = flujo.readInt();
                if (codigo == codigoEmpleado) {
                    String dni= flujo.readUTF();
                    String nombre = flujo.readUTF();
                    String apellido = flujo.readUTF();
                    String profesion = flujo.readUTF();
                    int diaI = flujo.readInt();
                    int mesI = flujo.readInt();
                    int añoI = flujo.readInt();
                    GregorianCalendar fechaInicio = new GregorianCalendar(añoI, mesI + 1, diaI);     
                    Empleado empleado = concreteFactory.crearEmpleado(dni, nombre,apellido, codigo, profesion, fechaInicio);
                    return true;
                }
            }
        } catch(IOException ex) {
            System.out.println("Problema de E/S: " + ex.getMessage());
        } finally {
            try {
                flujo.close();
            } catch(IOException ex) {
                System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
            }
        }
        return false;
    }
    
    public static ArrayList<Empleado> getContenido() {
        try {
            crearArchivo();
            ListaEmpleado.limpiarLista();
            for(int i=0; i<numRegistros; i++) 
                ListaEmpleado.agregarEmpleado(getEmpleado(i));            
        } catch(Exception ex) {
            System.out.println("Problema de E/S: " + ex.getMessage());
        } finally {
            try {
                flujo.close();
            } catch(IOException ex) {
                System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
            }
        }
        return ListaEmpleado.getLista();
    }
    
    public static int getNumRegistros() {
        try {
            crearArchivo();
            flujo.close();
        } catch(IOException ex) {
        } 
        return numRegistros;
    }        
    
    private static ArrayList<Empleado> ordenarPorNombre() {
        listaEmpleado = getContenido();
        Collections.sort(listaEmpleado);
        return listaEmpleado;
    }
    
    private static ArrayList<Empleado> ordenarPorCodigo(){
        listaEmpleado= getContenido();
        Collections.sort(listaEmpleado, new CompararEmpleadoPorCodigo());
        return listaEmpleado;
    }
    
    private static DefaultTableModel llenarTabla(ArrayList<Empleado> lista) {
        modelo = new DefaultTableModel();
        modelo.setColumnIdentifiers(columnas);
        for(int i=0; i<lista.size(); i++) {
            persona = lista.get(i);
            if(empleado instanceof Empleado) {
                empleado = (Empleado)persona;
                fila[0] = empleado.getCodigo();
                fila[1] = empleado.getNombre();
                fila[2] = empleado.getApellido();
                fila[3] = empleado.getDni();
                fila[4] = empleado.getProfesion();
                fila[5] = empleado.getFechaInicioCorta();
                modelo.addRow(fila);
            }
        }
        return modelo;
    }
    
    public static DefaultTableModel getLlenarTabla(int tipo) {
        switch(tipo) {
            case 1: 
                listaEmpleado = getContenido();
                break;
            case 2:
                listaEmpleado = ordenarPorNombre();
                break;
            case 3:
                listaEmpleado = ordenarPorCodigo();
        }             
        return llenarTabla(listaEmpleado);
    }
}
