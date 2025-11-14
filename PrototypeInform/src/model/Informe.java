package model;

import prototype.DocumentPrototype;

public class Informe implements DocumentPrototype {

    private String titulo;
    private String autor;
    private String contenido;

    public Informe(String titulo, String autor, String contenido) {
        this.titulo = titulo;
        this.autor = autor;
        this.contenido = contenido;
    }

    @Override
    public DocumentPrototype clonar() {
        return new Informe(titulo, autor, contenido);
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public void mostrar() {
        System.out.println("Informe: " + titulo + " - Autor: " + autor + " - Contenido: " + contenido);
    }
}