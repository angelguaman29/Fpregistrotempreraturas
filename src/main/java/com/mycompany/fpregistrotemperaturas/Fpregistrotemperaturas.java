/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fpregistrotemperaturas;

/**
 *
 * @author Angel G
 */
public class Fpregistrotemperaturas {

    public static void main(String[] args) {
         // Definición de datos básicos
        String[] ciudades = {"Loja", "Cuenca"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        String[] semanas = {"Semana 1", "Semana 2"};

        // Matriz 3D: temperaturas[ciudad][día][semana]
        // Ejemplo con valores de temperatura ficticios
        double[][][] temperaturas = {
            {   // Loja
                {20, 21}, // Lunes
                {22, 23}, // Martes
                {19, 20}, // Miércoles
                {21, 22}, // Jueves
                {20, 21}, // Viernes
                {18, 19}, // Sábado
                {19, 20}  // Domingo
            },
            {   // Cuenca
                {17, 18}, // Lunes
                {19, 20}, // Martes
                {18, 19}, // Miércoles
                {20, 21}, // Jueves
                {19, 20}, // Viernes
                {17, 18}, // Sábado
                {18, 19}  // Domingo
            }
        };

        // Recorrer cada ciudad
        for (int ciudad = 0; ciudad < ciudades.length; ciudad++) {
            System.out.println("\nCiudad: " + ciudades[ciudad]);

            // Recorrer cada semana
            for (int semana = 0; semana < semanas.length; semana++) {
                double suma = 0;

                // Recorrer cada día
                for (int dia = 0; dia < dias.length; dia++) {
                    suma += temperaturas[ciudad][dia][semana];
                }

                double promedio = suma / dias.length;
                System.out.println("  Promedio de " + semanas[semana] + ": " + String.format("%.2f", promedio) + "°C");
            }
        }
    }
}
