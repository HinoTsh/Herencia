/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.control.herencia;

/**
 *
 * @author AJSL
 */
public class Herencia {

    public static void main(String[] args) {

        // Objeto Estudiante
        Estudiante estudiante1 = new Estudiante(
                "Ana López",
                20,
                "AALP030201",
                "Sistemas",
                4
        );

        // Objeto Docente
        Docente docente1 = new Docente(
                "Carlos Pérez",
                40,
                "CAPE850101",
                "Programación",
                12000
        );

        // Objeto Administrativo
        Administrativo admin1 = new Administrativo(
                "Laura Gómez",
                35,
                "LAGO890212",
                "Recursos Humanos",
                "Coordinadora"
        );

        // Mostrar información
        estudiante1.mostrarDatosEstudiante();

        System.out.println();

        docente1.mostrarDatosDocente();

        System.out.println();

        admin1.mostrarDatosAdministrativo();
    }
}