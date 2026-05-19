/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.control.herencia;

/**
 *
 * @author AJSL
 */
public class Administrativo extends Persona {

    // Atributos propios
    private String area;
    private String puesto;

    // Constructor
    public Administrativo(String nombre, int edad, String curp,
                           String area, String puesto) {

        super(nombre, edad, curp);

        this.area = area;
        this.puesto = puesto;
    }

    // Método para mostrar datos
    public void mostrarDatosAdministrativo() {

        System.out.println("=== ADMINISTRATIVO ===");

        mostrarDatos();

        System.out.println("Área: " + area);
        System.out.println("Puesto: " + puesto);
    }
}