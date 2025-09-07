/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrotemperaturas;

/**
 *
 * @author JOEL REINOSO
 */
public class Registrotemperaturas {

    public static void main(String[] args) {
        // creando listas
        String[] ciudad = {"Quito", "Esmeraldas"};
        String[] dia = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
        String[] semana = {"Semana 1", "Semana 2"};

        // creando matriz 3D y agregando temperaturas
        double[][][] temperaturas = {
            { 
                //ciudad numero 1 Quito
                {10.2, 16.1}, 
                {16.5, 8.1}, 
                {10.8, 22.3}, 
                {15.0, 16.2}, 
                {20.1, 12.1}, 
                {8.3, 18.0}, 
                {16.8, 17.5}  
            },
            { 
                // ciudad numero 2 Esmeraldas
                {28.5, 35.0}, 
                {29.2, 28.4}, 
                {35.0, 31.2}, 
                {29.5, 30.0}, 
                {15.2, 28.0}, 
                {31.1, 33.0}, 
                {34.8, 14.4}  
            }
        };
        // bucles anidados para lectura de la matriz y calculos
        for (int c = 0; c < 2; c++) {
            System.out.println( ciudad[c]);
            for (int s = 0; s < 2; s++) {
                //variable para guardar la sumatoria
                double suma = 0;
                for (int d = 0; d < 7; d++) {
                    suma += temperaturas[c][d][s];
                }
                // operacion de promedio
                double promedio = suma / dia.length;
                // impresion de promedios con un decimal por ciudad y semana
                System.out.printf("  (%s) Promedio %.1fC%n", semana[s], promedio);
                
            }
        }
    }
}
 

