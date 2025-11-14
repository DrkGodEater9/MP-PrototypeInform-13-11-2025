package model;

import prototype.DocumentPrototype;

public class Carta implements DocumentPrototype {

    private String titulo;
    private String autor;
    private String contenido;

    public Carta(String titulo, String autor, String contenido) {
        this.titulo = titulo;
        this.autor = autor;
        this.contenido = contenido;
    }

    @Override
    public DocumentPrototype clonar() {
        return new Carta(titulo, autor, contenido);
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public void mostrar() {
        System.out.println("Carta: " + titulo + " - Autor: " + autor + " - Contenido: " + contenido);
    }
}