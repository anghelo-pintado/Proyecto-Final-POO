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
public class CompararAreaPorCodigo implements Comparator<Area> {
    
    public int compare(Area area1, Area area2){
       return area1.getCodigoA()-area2.getCodigoA();
    }
}
