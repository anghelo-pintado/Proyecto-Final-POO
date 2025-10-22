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
public class CompararPuestoPorCodigo implements Comparator<Puesto> {
    
    public int compare(Puesto puesto1, Puesto puesto2){
       return puesto1.getCodigoP()-puesto2.getCodigoP();
    }
}
