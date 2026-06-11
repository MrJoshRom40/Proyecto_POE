/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.Iterator;
import java.util.function.Predicate;

/**
 *
 * @author mr-josh-40
 */
public class Cola<T> implements Iterable<T>{
    private class Nodo {
        T dato;
        Nodo siguiente;

        public Nodo(T dato) {
            this.dato = dato;
        }
    }
    
    private Nodo primero;
    private Nodo fin;
    
    public void encolar(T dato){
        Nodo n = new Nodo(dato);
        if(primero == null)
            primero = fin = n;
        else{
            fin.siguiente = n;
            fin = n;
        }
    }
    
    public boolean desencolar() {
        if(primero == null)
            return false;
        
        Nodo n = primero;
        primero = primero.siguiente;
        return true;
    }
    
    public T buscarDato(Predicate<T> condicion){
        Nodo aux = primero;

        while(aux != null){
            if(condicion.test(aux.dato))
                return aux.dato;

            aux = aux.siguiente;
        }

        return null;
    }
    
    public boolean estaVacia() {
        return primero == null;
    }
    
    public Cola<T> filtrar(Predicate<T> condicion) {
        Cola<T> resultados = new Cola<>();
        Nodo aux = primero;
        while (aux != null) {
            if (condicion.test(aux.dato)) {
                resultados.encolar(aux.dato);
            }
            aux = aux.siguiente;
        }

        return resultados;
    }
    
    public int getTamanio(){
        int i = 0;
        Nodo aux = primero;
        while (aux != null){
            i++;
            aux = aux.siguiente;
        }
        return i;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Nodo aux = primero;

        while (aux != null) {
            sb.append(aux.dato).append('\n');
            aux = aux.siguiente;
        }

        return sb.toString();
    }
    
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {

            private Nodo actual = primero;

            @Override
            public boolean hasNext() {
                return actual != null;
            }

            @Override
            public T next() {
                T dato = actual.dato;
                actual = actual.siguiente;
                return dato;
            }
        };
    }

}
