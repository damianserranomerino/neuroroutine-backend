package com.neuroroutine.neuroroutine.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "estados_emocionales")
public class EstadoEmocional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "hijo_id", nullable = false)
    private Hijo hijo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private EstadoAnimo estado;

    @Column(nullable = false)
    private LocalDate fecha;

    public EstadoEmocional() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Hijo getHijo() { return hijo; }
    public void setHijo(Hijo hijo) { this.hijo = hijo; }

    public EstadoAnimo getEstado() { return estado; }
    public void setEstado(EstadoAnimo estado) { this.estado = estado; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}
