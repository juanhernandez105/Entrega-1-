/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taller1;

/**
 *
 * @author Juan
 */
public class Punto3D {
    private int x;
    private int y;
    private int z;
    
    public Punto3D(int x, int y, int z){
        this.x = x;
        this.y = x;
        this.z = z;
    }
    
    public void imprimir(){
        System.out.println("x: " + x + "; y: " + y + "; z: " + z);
    }
}
