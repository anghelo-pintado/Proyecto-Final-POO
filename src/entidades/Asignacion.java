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
public class Asignacion implements Comparable<Asignacion> {
    private GregorianCalendar fechaAsignacion;
    private GregorianCalendar fechaInicio;
    private GregorianCalendar fechaFin;
    private Empleado empleado;
    private Area area;
    private Puesto puesto;

    public Asignacion() {
        this(new GregorianCalendar(1000,0,1), 
                new GregorianCalendar(1000,0,1), 
                new GregorianCalendar(1000,0,1), 
                new Empleado(), new Area(), new Puesto());
    }

    public Asignacion(GregorianCalendar fechaAsignacion, GregorianCalendar fechaInicio, 
            GregorianCalendar fechaFin, Empleado empleado, Area area, Puesto puesto) {
        this.fechaAsignacion = fechaAsignacion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.empleado = empleado;
        this.area = area;
        this.puesto = puesto;
    }

    

    public void setFechaAsignacion(GregorianCalendar fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }
    
    public void setFechaAsignacion(int dia, int mes, int año) {
        fechaAsignacion = new GregorianCalendar(año, (mes-1), dia);
    }

    public void setFechaInicio(GregorianCalendar fechaInicio) {
        this.fechaInicio = fechaInicio;
    }
    
    public void setFechaInicio(int dia, int mes, int año) {
        fechaInicio = new GregorianCalendar(año, (mes-1), dia);
    }

    public void setFechaFin(GregorianCalendar fechaFin) {
        this.fechaFin = fechaFin;
    }
    
    public void setFechaFin(int dia, int mes, int año) {
        fechaFin = new GregorianCalendar(año, (mes-1), dia);
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public void setPuesto(Puesto puesto) {
        this.puesto = puesto;
    }

    public GregorianCalendar getFechaAsignacion() {
        return fechaAsignacion;
    }
    
    public String getFechaAsignacionCorta() {
        int dia, mes, año;
        dia = fechaAsignacion.get(Calendar.DAY_OF_MONTH);
        mes = fechaAsignacion.get(Calendar.MONTH)+1;
        año = fechaAsignacion.get(Calendar.YEAR);
        return (dia<=9?"0"+dia:dia) + "/" + (mes<=9?"0"+mes:mes) + "/" + año;
    }

    public GregorianCalendar getFechaInicio() {
        return fechaInicio;
    }
    
    public String getFechaInicioCorta() {
        int dia, mes, año;
        dia = fechaInicio.get(Calendar.DAY_OF_MONTH);
        mes = fechaInicio.get(Calendar.MONTH)+1;
        año = fechaInicio.get(Calendar.YEAR);
        return (dia<=9?"0"+dia:dia) + "/" + (mes<=9?"0"+mes:mes) + "/" + año;
    }

    public GregorianCalendar getFechaFin() {
        return fechaFin;
    }
    
    public String getFechaFinCorta() {
        int dia, mes, año;
        dia = fechaFin.get(Calendar.DAY_OF_MONTH);
        mes = fechaFin.get(Calendar.MONTH)+1;
        año = fechaFin.get(Calendar.YEAR);
        return (dia<=9?"0"+dia:dia) + "/" + (mes<=9?"0"+mes:mes) + "/" + año;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public Area getArea() {
        return area;
    }

    public Puesto getPuesto() {
        return puesto;
    }
    
    
    public int getTamaño() {
        return 600;
    }
    @Override
    public String toString() {
        return "\n\tFecha de asignacion: " + getFechaAsignacionCorta() + 
                "\n\tFecha de inicio: " + getFechaInicioCorta() + 
                "\n\tFecha de culminacion: " + getFechaFinCorta() + 
                "\n\tEmpleado: " + "\n\tArea: " + 
                getArea().toString() + "\n\tPuesto: " + getPuesto().toString();
    }

    @Override
    public int compareTo(Asignacion o) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
