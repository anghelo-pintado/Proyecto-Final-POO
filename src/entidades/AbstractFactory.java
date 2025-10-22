/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package entidades;

import java.util.*;

/**
 *
 * @author ACER
 */
public interface AbstractFactory {
    public Empleado crearEmpleado(String dni, String nombre, String apellido,int codigo, String profesion, GregorianCalendar fechaIngreso);
    public Puesto crearPuesto(int codigoP, String nombreP, int codigoArea, int maxEmpleados);
    public Area crearArea(int codigoA, String nombreA, int numeroEmpleados);
    public Empleado crearEmpleado();
    public Puesto crearPuesto();
    public Area crearArea();

    /**
     *
     * @param fechaAsignacion
     * @param fechaInicio
     * @param fechaFin
     * @param empleado
     * @param area
     * @param puesto
     * @return
     */
    public Asignacion crearAsignacion(GregorianCalendar fechaAsignacion, GregorianCalendar fechaInicio, GregorianCalendar fechaFin, Empleado empleado, Area area, Puesto puesto);
    public Asignacion crearAsignacion();
}
