package com.neuroroutine.neuroroutine.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "juegos_desbloqueados")
public class JuegoDesbloqueado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "hijo_id", nullable = false)
    private Hijo hijo;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_juego", nullable = false)
    private TipoJuego tipoJuego;

    @Column(name = "fecha_desbloqueo", nullable = false)
    private LocalDateTime fechaDesbloqueo = LocalDateTime.now();

    @Column(name = "desbloqueado_por")
    private Long psicologoId;

    public JuegoDesbloqueado() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Hijo getHijo() { return hijo; }
    public void setHijo(Hijo hijo) { this.hijo = hijo; }

    public TipoJuego getTipoJuego() { return tipoJuego; }
    public void setTipoJuego(TipoJuego tipoJuego) { this.tipoJuego = tipoJuego; }

    public LocalDateTime getFechaDesbloqueo() { return fechaDesbloqueo; }
    public void setFechaDesbloqueo(LocalDateTime fechaDesbloqueo) { this.fechaDesbloqueo = fechaDesbloqueo; }

    public Long getPsicologoId() { return psicologoId; }
    public void setPsicologoId(Long psicologoId) { this.psicologoId = psicologoId; }
}
