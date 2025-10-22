package entidades;

import java.util.*;

/**
 *
 * @author ACER
 */
public class Area implements Comparable<Area>{
    private int codigoA;
    private String nombreA;
    private int numeroEmpleados;
    private ArrayList<Puesto> puestos;

    public Area() {
        this(000000, "NN", 0);
    }

    public Area(int codigoA, String nombreA, int numeroEmpleados) {
        this.codigoA = codigoA;
        this.nombreA = nombreA;
        this.numeroEmpleados = numeroEmpleados;
        this.puestos = new ArrayList<>();
    }

    public void setCodigoA(int codigoA) {
        this.codigoA = codigoA;
    }

    public void setNombreA(String nombreA) {
        this.nombreA = nombreA;
    }

    public void setNumeroEmpleados(int numeroEmpleados) {
        this.numeroEmpleados = numeroEmpleados;
    }

    public void setPuestos(ArrayList<Puesto> puestos) {
        this.puestos = puestos;
    }

    public int getCodigoA() {
        return codigoA;
    }

    public String getNombreA() {
        return nombreA;
    }

    public int getNumeroEmpleados() {
        return numeroEmpleados;
    }
    
    public int getSumaEmpleados() {
        int sumaEmpleados = 0;
        for(int i = 0; i < getNumeroPuesto(); i++){
            Puesto puesto = getPuesto(i);
            if(puesto != null)
                sumaEmpleados += puesto.getMaxEmpleados();
            else 
                System.out.println("Advertencia: getPuesto(" + i + ") devolvió un puesto nulo.");
        }
        return sumaEmpleados;
    }
    
    public boolean hayVacantes() {
        return getNumeroEmpleados() > getSumaEmpleados();
    }
    
    public int getVacantes() {
        return getNumeroEmpleados() - getSumaEmpleados();
    }

    public ArrayList<Puesto> getPuestos() {
        return puestos;
    }
        
    public void agregarPuesto(Puesto puesto) {
        if(puesto != null) {
            puestos.add(puesto);
        }
    } 
    
    public void eliminarPuesto(int codigoPuesto) {
        puestos.removeIf(puesto -> puesto.getCodigoP() == codigoPuesto);
    }
    
    public String listarContenidoPuesto() {
        String contenido = "";
        int i = 0;
        Iterator<Puesto> iterador = puestos.iterator();
        while (iterador.hasNext()) {
            contenido += "\nPuesto[" + (i++) + "]: " + iterador.next();
        }
        return contenido;
    }

    public int getTamaño() {
        return getNombreA().length()*2 + 4 +
               4 + listarContenidoPuesto().length();
    }
    
    @Override
    public String toString() {
        return "\n\tCodigo: " + getCodigoA() + "\n\tNombre: " +
                getNombreA() + "\n\tNumero de empleados: " + getNumeroEmpleados() + 
                "Puestos:" + listarContenidoPuesto();
    }

    @Override
    public int compareTo(Area area) {
        return this.getNombreA().compareToIgnoreCase(area.getNombreA());
    }
    
     public int getNumeroPuesto() {
        return puestos.size();
    }
    
    public boolean estaVacio() {
        return puestos.isEmpty();
    }
       
    public Puesto getPuesto(int pos) {
        if(pos >= 0 && pos < getNumeroPuesto())
            return puestos.get(pos);
        return null;
    }
    
    public void ordenarPorNombre() {
        Collections.sort(puestos);
    }
    
    public void limpiarLista() {
        puestos.clear();
    }
}
