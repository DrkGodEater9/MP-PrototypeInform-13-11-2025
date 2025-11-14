/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import model.Carta;
import model.Factura;
import model.Informe;

/**
 *
 * @author DrkGodEater
 */
public class Main {

    public static void main(String[] args) {

        Informe informeBase = new Informe("Informe Trimestral", "Juan Perez", "Analisis financiero del Q1");
        informeBase.mostrar();

        Informe informe1 = (Informe) informeBase.clonar();
        informe1.setContenido("Analisis financiero del Q2");
        informe1.mostrar();

        Informe informe2 = (Informe) informeBase.clonar();
        informe2.setContenido("Analisis financiero del Q3");
        informe2.mostrar();
        System.out.println();

        Carta cartaBase = new Carta("Carta de Recomendacion", "Maria Lopez", "Contenido estandar de recomendacion");
        cartaBase.mostrar();

        Carta carta1 = (Carta) cartaBase.clonar();
        carta1.setContenido("Recomendacion para universidad");
        carta1.mostrar();

        Carta carta2 = (Carta) cartaBase.clonar();
        carta2.setContenido("Recomendacion para empresa");
        carta2.mostrar();
        System.out.println();

        Factura facturaBase = new Factura("Factura Servicios", "Carlos Ruiz", "Servicios de consultoria");
        facturaBase.mostrar();

        Factura factura1 = (Factura) facturaBase.clonar();
        factura1.setContenido("Servicios de desarrollo");
        factura1.mostrar();

        Factura factura2 = (Factura) facturaBase.clonar();
        factura2.setContenido("Servicios de mantenimiento");
        factura2.mostrar();
    }
    
}
