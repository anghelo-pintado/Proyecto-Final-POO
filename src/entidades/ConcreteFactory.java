/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.util.GregorianCalendar;

/**
 *
 * @author ACER
 */
public class ConcreteFactory implements AbstractFactory{
    private static ConcreteFactory instance;
    
    private ConcreteFactory(){
        
    }
    
    public static ConcreteFactory getInstance() {
        if(instance == null) {
            synchronized (ConcreteFactory.class){
                if(instance ==  null) {
                    instance = new ConcreteFactory();
                }
                
            }
        }
        return instance;
    }

    
    
    @Override
    public Empleado crearEmpleado(String dni, String nombre, String apellido, int codigo, String profesion, GregorianCalendar fechaInicio) {
        return new Empleado(dni, nombre, apellido, codigo, profesion, fechaInicio);
    }

    @Override
    public Puesto crearPuesto(int codigoP, String nombreP, int codigoArea, int maxEmpleados) {
        return new Puesto(codigoP, nombreP, codigoArea, maxEmpleados);
    }

    @Override
    public Area crearArea(int codigoA, String nombreA, int numeroEmpleados) {
        return new Area(codigoA, nombreA, numeroEmpleados);
    }

    @Override
    public Asignacion crearAsignacion(GregorianCalendar fechaAsignacion, GregorianCalendar fechaInicio, GregorianCalendar fechaFin, Empleado empleado, Area area, Puesto puesto) {
        return new Asignacion(fechaAsignacion, fechaInicio, fechaFin, empleado, area, puesto);
    }

    @Override
    public Empleado crearEmpleado() {
        return new Empleado();
    }

    @Override
    public Puesto crearPuesto() {
        return new Puesto();    }

    @Override
    public Area crearArea() {
        return new Area();    
    }

    @Override
    public Asignacion crearAsignacion() {
        return new Asignacion();
    }
    
}
