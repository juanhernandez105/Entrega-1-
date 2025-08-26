/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller1;

/**
 *
 * @author Juan
 */
public class Cuadrado {
    private Punto esquina;
    private double lado;
    
    public Cuadrado(Punto esquina, double lado){
        this.esquina = esquina;
        this.lado = lado;
    }
    
    public void imprimir(){
        System.out.print("esquina: ");
        esquina.imprimir();
        System.out.println("lado: " + lado);
    }
}
