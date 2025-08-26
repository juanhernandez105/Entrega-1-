/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller1;

/**
 *
 * @author Juan
 */
public class Circulo {
    private Punto esquina;
    private double radio;
    
    public Circulo(Punto esquina, double radio){
        this.esquina = esquina;
        this.radio = radio;
    }
    
    public void imprimir(){
        System.out.print("esquina: ");
        esquina.imprimir();
        System.out.println("radio: " + radio);
    }
    
}
