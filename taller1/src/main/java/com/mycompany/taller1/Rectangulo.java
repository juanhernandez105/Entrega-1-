/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller1;

/**
 *
 * @author Juan
 */
public class Rectangulo {
    private Punto esquina;
    private double lado1;
    private double lado2;
    
    public Rectangulo(Punto esquina, double lado1, double lado2){
        this.esquina = esquina;
        this.lado1 = lado1;
        this.lado2 = lado2;
    }
    
    public void imprimir(){
        System.out.print("esquina: ");
        esquina.imprimir();
        System.out.println("lado 1:" + lado1 + "; lado2: " + lado2);
    }
} 
