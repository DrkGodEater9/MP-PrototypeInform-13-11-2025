package model;

import prototype.DocumentPrototype;

public class Factura implements DocumentPrototype {

    private String titulo;
    private String autor;
    private String contenido;

    public Factura(String titulo, String autor, String contenido) {
        this.titulo = titulo;
        this.autor = autor;
        this.contenido = contenido;
    }

    @Override
    public DocumentPrototype clonar() {
        return new Factura(titulo, autor, contenido);
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public void mostrar() {
        System.out.println("Factura: " + titulo + " - Autor: " + autor + " - Contenido: " + contenido);
    }
}