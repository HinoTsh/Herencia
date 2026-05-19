/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.control.herencia;

/**
 *
 * @author AJSL
 */
public class Docente extends Persona {

    // Atributos propios
    private String materia;
    private double sueldo;

    // Constructor
    public Docente(String nombre, int edad, String curp,
                    String materia, double sueldo) {

        super(nombre, edad, curp);

        this.materia = materia;
        this.sueldo = sueldo;
    }

    // Método para mostrar datos
    public void mostrarDatosDocente() {

        System.out.println("=== DOCENTE ===");

        mostrarDatos();

        System.out.println("Materia: " + materia);
        System.out.println("Sueldo: " + sueldo);
    }
}