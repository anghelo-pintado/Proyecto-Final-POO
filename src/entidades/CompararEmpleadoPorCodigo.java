/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;
import java.util.*;
/**
 *
 * @author alonz
 */
public class CompararEmpleadoPorCodigo implements Comparator<Empleado>{
    
    public int compare(Empleado empleado1, Empleado empleado2){
       return empleado1.getCodigo()-empleado2.getCodigo();
    }
}
