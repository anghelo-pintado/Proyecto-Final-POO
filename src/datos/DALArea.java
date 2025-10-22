    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;
import entidades.*;
import entidades.CompararAreaPorCodigo;
import java.util.*;
import java.io.*;
import javax.swing.table.*;
/**
 *
 * @author alonz
 */
public class DALArea {
    private static RandomAccessFile flujo;
    private static final int TAMREG = 4400;
    private static int numRegistros;
    private static String nArchivo = "area.txt";
    private static ArrayList<Area> lista;
    private static DefaultTableModel modelo;
    private static String columnas[] = {"Codigo de Area","Nombre de Area","N° Empleados","Codigo"};
    private static Object fila[] = new Object[columnas.length]; 
    private static ConcreteFactory concreteFactory = ConcreteFactory.getInstance();
    private static Area area = concreteFactory.crearArea();
    private int numeroPuestos = -1;
    
    public static String crearArchivo() {
        try {
            flujo = new RandomAccessFile(nArchivo, "rw");
            numRegistros = (int)Math.ceil((double)flujo.length()/(double)TAMREG);
        } catch (IOException ex) {
            return "Problema al crear el flujo: " + ex.getMessage();
        }
        return null;
    }
    
    public static String escribirArea(Area area) {
        String mensaje = "";
        try {
            crearArchivo();
            flujo.close();
            mensaje = setArea(numRegistros, area);
            if(mensaje.compareTo("ok")==0) {
                numRegistros++;
            }
        } catch(IOException ex) {
            mensaje = "Excepción: " + ex.getMessage();           
        } 
        return mensaje;        
    }
    
    public static String setArea(int posicion, Area area) {
    String mensaje = "";
    try {
        if (area.getTamaño() > TAMREG) {
            mensaje = "Tamaño de registro insuficiente";
        } else {
            crearArchivo();
            flujo.seek(posicion * TAMREG);
            flujo.writeInt(area.getCodigoA());
            flujo.writeUTF(area.getNombreA());
            flujo.writeInt(area.getNumeroEmpleados());

            for (int i = 0; i < area.getNumeroPuesto(); i++) {
                Puesto puesto = area.getPuesto(i);
                flujo.writeInt(puesto.getCodigoP());
                flujo.writeUTF(puesto.getNombreP());
                flujo.writeInt(puesto.getCodigoArea());
                flujo.writeInt(puesto.getMaxEmpleados());
            }

            mensaje = "ok";
        }
    } catch (IOException ex) {
        mensaje = "Excepción: " + ex.getMessage();
    } finally {
        try {
            flujo.close();
        } catch (IOException ex) {
            mensaje = "El flujo ya estaba cerrado: " + ex.getMessage();
        }
    }
    return mensaje;
}
    
    public static Area getArea(int pos) {
        String nombreA, nombreP;
        int codigoA, numeroEmpleados, codigoP, codigoArea, maxEmpleados;
        Area area = null;
        ArrayList<Puesto> listaPuesto = new ArrayList<>();
        try {
            crearArchivo();
            flujo.seek(pos * TAMREG);
            codigoA = flujo.readInt();
            nombreA = flujo.readUTF();
            numeroEmpleados = flujo.readInt();
            area = concreteFactory.crearArea(codigoA, nombreA, numeroEmpleados);
            for(int i = 0; i < area.getNumeroPuesto(); i++) {
                codigoP = flujo.readInt();
                nombreP = flujo.readUTF();
                codigoArea = flujo.readInt();
                maxEmpleados = flujo.readInt();
                Puesto puesto = concreteFactory.crearPuesto(codigoP, nombreP, codigoArea, maxEmpleados); 
                listaPuesto.add(puesto);
            }
            area.setPuestos(listaPuesto);      
        } catch(IOException ex) {
            System.out.println("Problema de E/S: " + ex.getMessage());
        } finally {
            try {
                flujo.close();
            } catch(IOException ex) {
                System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
            }
        }
        return area;
    }
    
    public static Area getAreaPorCodigo(int codigoAreaBuscado) {
        ArrayList<Puesto> listaPuesto = new ArrayList<>();
        try {
            crearArchivo();
            for (int i = 0; i < numRegistros; i++) {
                flujo.seek(i * TAMREG);
                int codigoA = flujo.readInt();
                if (codigoA == codigoAreaBuscado) {
                    String nombreA = flujo.readUTF();
                    int numeroEmpleados = flujo.readInt();
                    Area area = concreteFactory.crearArea(codigoA, nombreA, numeroEmpleados);
                    for(int j = 0; j < getCantidadPuesto(codigoAreaBuscado); j++) {
                        int codigoP = flujo.readInt();
                        String nombreP = flujo.readUTF();
                        int codigoArea = flujo.readInt();
                        int maxEmpleados = flujo.readInt();
                        Puesto puesto = concreteFactory.crearPuesto(codigoP, nombreP, codigoArea, maxEmpleados); 
                        listaPuesto.add(puesto);
                    }
                    area.setPuestos(listaPuesto);
                    return area;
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
        return null;
    }
    
    public static Puesto getPuestoPorCodigo(int codigoPuestoBuscado) {
        String nombreP;
        int codigoPuesto, codigoArea, maxEmpleados;
        Puesto puesto = null;
        try {
            crearArchivo();
            for (int i = 0; i < numRegistros; i++) {
                flujo.seek(i * TAMREG);
                int codigoP = flujo.readInt();
                if (codigoP == codigoPuestoBuscado) {
                    nombreP = flujo.readUTF();
                    codigoPuesto = flujo.readInt();
                    codigoArea = flujo.readInt();
                    maxEmpleados = flujo.readInt();
                    puesto = concreteFactory.crearPuesto(codigoPuesto,nombreP,codigoArea, maxEmpleados);
                    return puesto;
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
        return null;
    }
    
    public static int getPosicionAreaPorCodigo(int codigoAreaBuscado) {
        try {
            crearArchivo();
            for (int i = 0; i < numRegistros; i++) {
                flujo.seek(i * TAMREG);
                int codigoA = flujo.readInt();
                if (codigoA == codigoAreaBuscado) {
                    String nombreA = flujo.readUTF();
                    int numeroEmpleados = flujo.readInt();
                    Area area = concreteFactory.crearArea(codigoA, nombreA, numeroEmpleados);
                    if (area != null) {
                        return i;
                    }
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
        return -1;
    }
    
    public static String setPuesto(int posicion, Puesto puesto) {
        String mensaje = "";
        int posicionArea = -1;
        Area auxArea = null;
        try {
            posicionArea = DALArea.getPosicionAreaPorCodigo(puesto.getCodigoArea());
            auxArea = DALArea.getAreaPorCodigo(posicionArea);
            if (area != null && posicionArea != -1) {
                if(auxArea.getTamaño() > TAMREG) {
                mensaje = "Tamaño de registro insuficiente";
                } else {
                    crearArchivo();
                    flujo.seek(posicionArea * TAMREG);
                    int codigoA = flujo.readInt();
                    String nombreA = flujo.readUTF();
                    int numeroEmpleados = flujo.readInt();
                    Area area = concreteFactory.crearArea(codigoA, nombreA, numeroEmpleados);
                    if (posicion >= 0 && posicion < area.getNumeroPuesto()) {
                        area.getPuestos().set(posicion, puesto);
                        DALArea.setArea(posicionArea, area);
                        mensaje= "ok";  
                    }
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
    
    public static Puesto getPuesto(int pos) {
        String nombreP;
        int codigoP, codigoArea, maxEmpleados;
        Puesto puesto = null;
        try {
            crearArchivo();
            flujo.seek(pos * TAMREG);
            nombreP = flujo.readUTF();
            codigoP = flujo.readInt();
            codigoArea = flujo.readInt();
            maxEmpleados = flujo.readInt();
            puesto = concreteFactory.crearPuesto( codigoP,nombreP, codigoArea, maxEmpleados);  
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
    
    public static String escribirPuesto(Puesto puesto) {
    String mensaje = "";
    int posicionArea = -1;

    crearArchivo();
    posicionArea = DALArea.getPosicionAreaPorCodigo(puesto.getCodigoArea());
    if (posicionArea != -1) {
        Area area = DALArea.getArea(posicionArea);
        
        if (area != null) {
            if (area.hayVacantes()) {
                area.agregarPuesto(puesto);
                DALArea.setArea(posicionArea, area);
                mensaje = "ok";
            } else {
                mensaje = "No hay vacantes disponibles.";
            }
        }
    }
    try {
        flujo.close();
    } catch (IOException ex) {
        mensaje = "El flujo ya estaba cerrado: " + ex.getMessage();
    }
    return mensaje;
}

    public static String eliminarPuesto(Puesto puesto) {
    String mensaje = "ok";
    crearArchivo();
    int posicionArea = DALArea.getPosicionAreaPorCodigo(puesto.getCodigoArea());
    if (posicionArea != -1) {
        Area area = DALArea.getArea(posicionArea);
        if (area != null) {
            area.eliminarPuesto(puesto.getCodigoP());
            DALArea.setArea(posicionArea, area);
        } else {
            mensaje = "Área o Puesto no encontrada";
        }
    } else {
        mensaje = "Área no encontrada en el arreglo";
    }
    try {
        if (flujo != null) {
            flujo.close();
        }
    } catch(IOException ex) {
        System.out.println("El flujo ya estaba cerrado: " + ex.getMessage());
    }
    return mensaje;
}


    public static boolean validarCodigoPuestoUnico(int codigoPuesto) {
        List<Puesto> listaPuestos = getContenidoPuesto();
        return listaPuestos.stream().noneMatch(puesto -> puesto.getCodigoP() == codigoPuesto);
    }
    
    public static boolean validarCodigoAreaUnico(int codigoArea) {
        List<Area> listaAreas = getContenidoArea();
        return listaAreas.stream().noneMatch(area -> area.getCodigoA() == codigoArea);
    }
    
    public static ArrayList<Puesto> getContenidoPuesto() {
        try {
            crearArchivo();
            ArrayList<Area> listaAreas = getContenidoArea();
            ListaPuesto.limpiarLista();
            System.out.print(listaAreas.toString());
            for (Area area : listaAreas) {
                System.out.print(area.toString());
                ListaPuesto.setPuestos(area.getPuestos());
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
    
    public static int getCantidadPuesto(int codigoArea) {
        int contador = 0;
            ArrayList<Puesto> listaPuestos = getContenidoPuesto();
            System.out.print(listaPuestos.size());
            for (int i = 0; i < listaPuestos.size(); i++) {
                Puesto puesto = listaPuestos.get(i);
                
                    if (puesto.getCodigoArea() == codigoArea){
                        
                        contador++;
                    }
            }
        return contador;
    }

    public static ArrayList<Area> getContenidoArea() {
        try {
            crearArchivo();
            ListaArea.limpiarLista();
            for(int i=0; i<numRegistros; i++){
                ListaArea.agregarArea(getArea(i));  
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
        return ListaArea.getLista();
    }
    
    public static int getNumRegistros() {
        try {
            crearArchivo();
            flujo.close();
        } catch(IOException ex) {
        } 
        return numRegistros;
    }        
    
    private static ArrayList<Area> ordenarPorNombre() {
        lista = getContenidoArea();
        Collections.sort(lista);
        return lista;
    }
    
    private static ArrayList<Area> ordenarPorCodigo(){
        lista= getContenidoArea();
        Collections.sort(lista, new CompararAreaPorCodigo());
        return lista;
    }
    
    private static DefaultTableModel llenarTabla(ArrayList<Area> lista) {
        modelo = new DefaultTableModel();
        modelo.setColumnIdentifiers(columnas);
        for(int i=0; i<lista.size(); i++) {
            area = lista.get(i);
            if(area instanceof Area) {
                area = (Area)area;
                fila[0] = area.getCodigoA();
                fila[1] = area.getNombreA();
                fila[2] = area.getNumeroEmpleados();
                modelo.addRow(fila);
            }
        }
        return modelo;
    }
    
    public static DefaultTableModel getLlenarTabla(int tipo) {
        switch(tipo) {
            case 1: 
                lista = getContenidoArea();
                break;
            case 2:
                lista = ordenarPorNombre();
                break;
            case 3:
                lista = ordenarPorCodigo();
        }             
        return llenarTabla(lista);
    }
}
