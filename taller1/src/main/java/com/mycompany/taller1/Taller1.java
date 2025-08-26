/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.taller1;

/**
 *
 * @author Juan
 */
public class Taller1 {

    public static void main(String[] args) {
        Punto p1 = new Punto(2, 3);
        Punto p2 = new Punto(5, 7);
        
        Linea linea = new Linea(p1, p2);
        Circulo circulo = new Circulo(new Punto(1, 1), 4.5);
        Rectangulo rect = new Rectangulo(new Punto(0, 0), 10, 5);
        Cuadrado cuad = new Cuadrado(new Punto(2, 2), 6);
        Punto3D p3d = new Punto3D(3, 4, 8);
        
        System.out.println("=== Punto ===");
        p1.imprimir();
        
        System.out.println("\n=== Linea ===");
        linea.imprimir();
        
        System.out.println("\n=== Circulo ===");
        circulo.imprimir();
        
        System.out.println("\n=== Rectangulo ===");
        rect.imprimir();
        
        System.out.println("\n=== Cuadrado ===");
        cuad.imprimir();
        
        System.out.println("\n=== Punto3D ===");
        p3d.imprimir();
        
    }
}
