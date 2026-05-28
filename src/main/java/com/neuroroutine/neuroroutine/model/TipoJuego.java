package com.neuroroutine.neuroroutine.model;

public enum TipoJuego {

    JUEGO_1("Mundo Explorer", "Explora el globo terráqueo girando con tu dedo"),
    JUEGO_2("Memory Flash", "Encuentra los pares de imágenes iguales antes de que se acabe el tiempo"),
    JUEGO_3("Sigue la Estrella", "Mantén los ojos en la estrella y tócala cada vez que se detenga");

    private final String titulo;
    private final String descripcion;

    TipoJuego(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
