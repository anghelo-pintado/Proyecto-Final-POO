/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author ACER
 */
public class Puesto implements Comparable<Puesto> {
    private int codigoP;
    private String nombreP;
    private int codigoArea;
    private int maxEmpleados;

    public Puesto() {
        this(000000, "NN", 000000, 0);
    }
    
    public Puesto(int codigoP, String nombreP, int codigoArea, int maxEmpleados) {
        this.codigoP = codigoP;
        this.nombreP = nombreP;
        this.codigoArea = codigoArea;
        this.maxEmpleados = maxEmpleados;
    }

    public void setCodigoP(int codigoP) {
        this.codigoP = codigoP;
    }

    public void setNombreP(String nombreP) {
        this.nombreP = nombreP;
    }

    public void setCodigoArea(int codigoArea) {
        this.codigoArea = codigoArea;
    }

    public void setMaxEmpleados(int maxEmpleados) {
        this.maxEmpleados = maxEmpleados;
    }

    public int getCodigoP() {
        return codigoP;
    }

    public String getNombreP() {
        return nombreP;
    }

    public int getCodigoArea() {
        return codigoArea;
    }

    public int getMaxEmpleados() {
        return maxEmpleados;
    }
    
    public int getTamaño() {
        return getNombreP().length()*2 + 4 +
                4 + 4;
    }
    
    @Override
    public String toString() {
        return "\n\tCodigo: " + getCodigoP() + "\n\tNombre: " +
                getNombreP() + "\n\tCodigo del area: " + getCodigoArea() + 
                "\n\tNumero maximo de empleados: " + getMaxEmpleados();
    }

    @Override
    public int compareTo(Puesto puesto) {
        return this.getNombreP().compareToIgnoreCase(puesto.getNombreP());
    }
   
}
