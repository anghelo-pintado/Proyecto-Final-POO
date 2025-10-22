/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.util.*;

/**
 *
 * @author ACER
 */
public class Empleado extends Persona implements Comparable<Empleado>{
    private int codigo;
    private String profesion;
    private GregorianCalendar fechaIngreso;

    public Empleado() {
        super();
        codigo = 000000;
        profesion = "NN";
        fechaIngreso = new GregorianCalendar(1000,0,1);
    }

    public Empleado(String dni, String nombre, String apellido, 
            int codigo, String profesion, GregorianCalendar fechaIngreso) {
        super(dni, nombre, apellido);
        this.codigo = codigo;
        this.profesion = profesion;
        this.fechaIngreso = fechaIngreso;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public void setFechaInicio(GregorianCalendar fechaInicio) {
        this.fechaIngreso = fechaInicio;
    }
    
    public void setFechaInicio(int dia, int mes, int año) {
        fechaIngreso = new GregorianCalendar(año, (mes-1), dia);
    }

    public int getCodigo() {
        return codigo;
    }

    public String getProfesion() {
        return profesion;
    }

    public GregorianCalendar getFechaInicio() {
        return fechaIngreso;
    }
    
    public String getFechaInicioCorta() {
        int dia, mes, año;
        dia = fechaIngreso.get(Calendar.DAY_OF_MONTH);
        mes = fechaIngreso.get(Calendar.MONTH)+1;
        año = fechaIngreso.get(Calendar.YEAR);
        return (dia<=9?"0"+dia:dia) + "/" + (mes<=9?"0"+mes:mes) + "/" + año;
    }
    
    public int getTamaño() {
        return super.toString().length() * 2 + getProfesion().length()*2 +
                12 + 4 + 12;
    }
     
    @Override
    public String toString() {
        return super.toString() + "\n\tCodigo: " + getCodigo() + "\n\tProfesion: " +
                getProfesion() + "\n\tFecha de incio: " + getFechaInicioCorta();
    }

    @Override
    public String getFuncion() {
        return "\n\tEmpleado: " + getApellido() + ", " + getNombre() + 
                " tiene el trabajo de " + getProfesion();
    }

    @Override
    public int compareTo(Empleado empleado) {
        return this.getNombre().compareToIgnoreCase(empleado.getNombre());

    }
    
}
