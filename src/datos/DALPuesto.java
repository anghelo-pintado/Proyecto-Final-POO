/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;
import entidades.*;
import java.util.*;
import java.io.*;
import javax.swing.table.*;
import datos.*;
/**
 *
 * @author alonz
 */
/*public class DALPuesto {
    private static RandomAccessFile flujo;
    private static final int TAMREG = 400;
    private static int numRegistros;
    private static String nArchivo = "puesto.txt";
    private static ArrayList<Puesto> listaPuesto;
    private static DefaultTableModel modelo;
    private static String columnas[] = {"Codigo de Puesto","Nombre de Puesto","Codigo de Area", "Numero maximo de empleados"};
    private static Object fila[] = new Object[columnas.length]; 
    private static ConcreteFactory concreteFactory = ConcreteFactory.getInstance();
    private static Puesto puesto = concreteFactory.crearPuesto();
    private static Area area = concreteFactory.crearArea();
    
    public static String actualizarNumeroVacantes(int posicion) {
        String mensaje = "";
        try {
            if(puesto.getTamaño()+4 > TAMREG) {
                mensaje = "Tamaño de registro insuficiente";
            } else {
                if(posicion != -1){
                crearArchivo();
                flujo.seek( posicion * TAMREG);
                int capacidad = flujo.readInt();
                capacidad--;
                flujo.seek( posicion * TAMREG);
                flujo.writeInt(capacidad);
                mensaje= "ok";
                }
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
    
    public static ArrayList<Puesto> getContenidoPorArea(int codigoArea) {
        ArrayList<Puesto> listaPuestoArea = new ArrayList<>();
        for (Puesto puesto : listaPuestoArea) {
            if (area.getCodigoA() == codigoArea) {
                listaPuestoArea = area.getPuestos();
                break; 
            }
        }
        return listaPuestoArea;
    }
  
    public static int buscarPuesto(int codigoBuscado){
        for(Puesto puesto: listaPuesto){
            if(puesto.getCodigoP()== codigoBuscado)
            return listaPuesto.indexOf(puesto);    
        }
        return -1;
     
    }
    
    public static boolean validarCodigoPuestoUnico(int codigoPuesto) {
        ArrayList<Puesto> listaPuestos = getContenido();
        for (Puesto puesto : listaPuestos) {
            if (puesto.getCodigoP() == codigoPuesto) {
                return false;
            }
        }
        return true; 
    }
    
    public static Puesto puestoPorCodigo(int codigoPuesto) {
        ArrayList<Puesto> listaPuestos = getContenido();
        for (Puesto puesto : listaPuestos) {
            if (puesto.getCodigoP() == codigoPuesto) {
                return puesto;
            }
        }
        return null; 
    }
    
    public static int getPosicionPorCodigo(int codigoPuesto) {
        try {
             crearArchivo();
            for (int i = 0; i < numRegistros; i++){
            flujo.seek(i * TAMREG);
            int codigoP = flujo.readInt();
            if(codigoP== codigoPuesto){;
            int codigoArea = flujo.readInt();
            String nombreP = flujo.readUTF();
            int maxEmpleados = flujo.readInt();
            Puesto puesto = concreteFactory.crearPuesto(codigoP, nombreP, codigoArea, maxEmpleados);  
            return i;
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
    return -1;
}
    public static boolean validarExistenciaPuesto(int codigoPuesto) {
        ArrayList<Puesto> listaPuestos = getContenido();
        for (Puesto puesto : listaPuestos) {
            if (puesto.getCodigoP() == codigoPuesto) {
                return true;
            }
        }
        return false; 
    }
    
    public static String crearArchivo() {
        try {
            flujo = new RandomAccessFile(nArchivo, "rw");
            numRegistros = (int)Math.ceil((double)flujo.length()/(double)TAMREG);
        } catch (IOException ex) {
            return "Problema al crear el flujo: " + ex.getMessage();
        }
        return null;
    }
    
    public static String escribirPuesto(Puesto puesto) {
        String mensaje = "";
        try {
            crearArchivo();
            flujo.close();
            mensaje = setPuesto(numRegistros, puesto);
            if(mensaje.compareTo("ok")==0) {
                numRegistros++;
            }
        } catch(IOException ex) {
            mensaje = "Excepción: " + ex.getMessage();           
        } 
        return mensaje;        
    }
    
    public static String setPuesto(int posicion, Puesto puesto) {
        String mensaje = "";
        try {
            if(puesto.getTamaño()+4 > TAMREG) {
                mensaje = "Tamaño de registro insuficiente";
            } else {
                crearArchivo();
                flujo.seek( posicion * TAMREG);
                flujo.writeInt(puesto.getCodigoP());
                flujo.writeUTF(puesto.getNombreP());
                flujo.writeInt(puesto.getCodigoArea());
                flujo.writeInt(puesto.getMaxEmpleados());
                mensaje= "ok";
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
    
    public static Puesto getPuesto(int pos) {
        String nombreP;
        int codigoP,codigoArea, maxEmpleados;
        Puesto puesto = null;
        try {
            crearArchivo();
            flujo.seek(pos * TAMREG);
            codigoP = flujo.readInt();
            nombreP = flujo.readUTF();
            codigoArea = flujo.readInt();
            maxEmpleados = flujo.readInt();
            puesto = concreteFactory.crearPuesto(codigoP, nombreP, codigoArea, maxEmpleados);           
        } catch(IOException ex) {
            System.out.println("Problema de E/S: " + ex.getMessage());
        } finally {
            try {
                flujo.close();
            } catch(IOException ex) {
                System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
            }
        }
        return puesto;
    }
    
    public static Puesto getPuestoPorCodigo(int codigoPuesto) {
        
        try {
             crearArchivo();
            for (int i = 0; i < numRegistros; i++){
            flujo.seek(i * TAMREG);
            int codigoP = flujo.readInt();
            if(codigoP== codigoPuesto){;
            int codigoArea = flujo.readInt();
            String nombreP = flujo.readUTF();
            
            int maxEmpleados = flujo.readInt();
            Puesto puesto = concreteFactory.crearPuesto(codigoP, nombreP, codigoArea, maxEmpleados);  
            return puesto;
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
    
    public static ArrayList<Puesto> getContenido() {
        try {
            crearArchivo();
            ListaPuesto.limpiarLista();
            for(int i=0; i<numRegistros; i++){ 
                ListaPuesto.agregarPuesto(getPuesto(i));
            }
        } catch(Exception ex) {
            System.out.println("Problema de E/S: " + ex.getMessage());
        } finally {
            try {
                flujo.close();
            } catch(IOException ex) {
                System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
            }
        }
        return ListaPuesto.getLista();
    }
    
    
    public static int getNumRegistros() {
        try {
            crearArchivo();
            flujo.close();
        } catch(IOException ex) {
        } 
        return numRegistros;
    }        
    
    private static ArrayList<Puesto> ordenarPorNombre() {
        listaPuesto = getContenido();
        Collections.sort(listaPuesto);
        return listaPuesto;
    }
    
    private static ArrayList<Puesto> ordenarPorCodigo(){
        listaPuesto= getContenido();
        Collections.sort(listaPuesto, new CompararPuestoPorCodigo());
        return listaPuesto;
    }
    
    private static DefaultTableModel llenarTabla(ArrayList<Puesto> lista) {
        modelo = new DefaultTableModel();
        modelo.setColumnIdentifiers(columnas);
        for(int i=0; i<lista.size(); i++) {
            puesto = lista.get(i);
            if(puesto instanceof Puesto) {
                puesto = (Puesto)puesto;
                fila[0] = puesto.getCodigoP();
                fila[1] = puesto.getNombreP();
                fila[2] = puesto.getCodigoArea();
                fila[3] = puesto.getMaxEmpleados();
                modelo.addRow(fila);
            }
        }
        return modelo;
    }
    
    public static DefaultTableModel getLlenarTabla(int tipo) {
        switch(tipo) {
            case 1: 
                listaPuesto = getContenido();
                break;
            case 2:
                listaPuesto = ordenarPorNombre();
                break;
            case 3:
                listaPuesto = ordenarPorCodigo();
        }             
        return llenarTabla(listaPuesto);
    }
    
    
}*/
