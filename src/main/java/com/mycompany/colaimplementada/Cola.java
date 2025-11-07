/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.colaimplementada;

/**
 *
 * @author SO_LAB1_PC07
 */
public class Cola {
    private Nodo frente;
    private int tamaño;
    private Nodo ultimo;
    
    public boolean encolar(int dato){
        Nodo nuevo = new Nodo(dato);
        boolean res = false;
        if(isEmpty()){
            frente = nuevo;
            ultimo = nuevo;
            res= true;
        }
        else{
            ultimo.siguiente=nuevo;
            ultimo=nuevo;
            res=true;
        }
        return res;
    } 
    public String desencolar(){
        if(isEmpty()){
            return "Cola Vacia";
        }
        else{
            int datoe = frente.dato; 
            frente=frente.siguiente;
            return "Valor eliminado: "+datoe;
        }
    }
    public boolean isEmpty(){
        boolean res;
        if(frente==null){
            res = true;
            return res;
        }
        else{
            res=false;
        }
        return res;
    }
    public int peek(){
        return frente.dato;
    }
    public boolean isfull(){
        return true;
    }
    public void mostrarNumeros(){
        if (isEmpty()) {
        System.out.println("Cola vacía");
    } else {
        Nodo actual = frente; 
        while (actual != null) { 
            System.out.println("Numero: " + actual.dato);
            actual = actual.siguiente; 
        }
    }    
        
    }
    public void mostrar(){
        encolar(3);
        encolar(6);
        encolar(9);
        System.out.println("NUMEROS INGRESADOS");
        mostrarNumeros();
        System.out.println(desencolar());
        System.out.println("¿La cola esta vacia? "+isEmpty());
        System.out.println("Ultimo numero de la cola: "+ peek());   
        System.out.println("NUMEROS INGRESADOS");
        mostrarNumeros();

    }
    
}

    

