package com.neuroroutine.neuroroutine.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "notas_evolucion")
public class Anotacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "hijo_id", nullable = false)
    private Hijo hijo;

    @Column(nullable = false, length = 500)
    private String texto;

    @Column(nullable = false)
    private LocalDate fecha;

    public Anotacion() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Hijo getHijo() { return hijo; }
    public void setHijo(Hijo hijo) { this.hijo = hijo; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}
