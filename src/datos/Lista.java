/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author ACER
 * @param <T>
 */
public class Lista<T> {
    private ArrayList<T> lista = new ArrayList<>();
    private Iterator<T> iterador;
    
    public int getNumeroElementos() {
        return lista.size();
    }
    
    public boolean estaVacio() {
        return lista.isEmpty();
    }
       
    public T getElemento(int pos) {
        if(pos>=0 && pos<lista.size())
            return lista.get(pos);
        return null;
    }
    
    public void agregarElemento(T val) {
        if(val != null) {
            lista.add(val);
        }
    }
    
    public String listarContenido() {
        String contenido = "";
        int i=0;
        iterador = lista.iterator();
        while(iterador.hasNext())
            contenido += "\nArea[" + (i++) + "]:" + iterador.next();
        return contenido;
    }   
    
    public void setLista(ArrayList<T> nuevaLista) {
        lista = nuevaLista;
    }
    
    public ArrayList<T> getLista() {
        return lista;
    }
    
    public void limpiarLista() {
        lista.clear();
    }
}
