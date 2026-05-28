package com.neuroroutine.neuroroutine.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "recompensas_canjeadas")
public class RecompensaCanjeada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "recompensa_id", nullable = false)
    private Recompensa recompensa;

    @ManyToOne
    @JoinColumn(name = "hijo_id", nullable = false)
    private Hijo hijo;

    @Column(name = "fecha_canje", nullable = false)
    private LocalDateTime fechaCanje;

    public RecompensaCanjeada() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Recompensa getRecompensa() { return recompensa; }
    public void setRecompensa(Recompensa recompensa) { this.recompensa = recompensa; }

    public Hijo getHijo() { return hijo; }
    public void setHijo(Hijo hijo) { this.hijo = hijo; }

    public LocalDateTime getFechaCanje() { return fechaCanje; }
    public void setFechaCanje(LocalDateTime fechaCanje) { this.fechaCanje = fechaCanje; }
}
