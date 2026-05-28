package com.neuroroutine.neuroroutine.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "progreso_misiones")
public class ProgresoMision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "hijo_id", nullable = false)
    private Hijo hijo;

    @ManyToOne
    @JoinColumn(name = "mision_id", nullable = false)
    private Mision mision;

    @ManyToOne
    @JoinColumn(name = "horario_id")
    private HorarioMision horario;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false)
    private Boolean completado = false;

    @Column(name = "pendiente_validacion")
    private Boolean pendienteValidacion = false;

    @Column(name = "xp_ganado")
    private Integer xpGanado = 0;

    public ProgresoMision() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Hijo getHijo() { return hijo; }
    public void setHijo(Hijo hijo) { this.hijo = hijo; }

    public Mision getMision() { return mision; }
    public void setMision(Mision mision) { this.mision = mision; }

    public HorarioMision getHorario() { return horario; }
    public void setHorario(HorarioMision horario) { this.horario = horario; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public Boolean getCompletado() { return completado; }
    public void setCompletado(Boolean completado) { this.completado = completado; }

    public Boolean getPendienteValidacion() { return pendienteValidacion; }
    public void setPendienteValidacion(Boolean pendienteValidacion) { this.pendienteValidacion = pendienteValidacion; }

    public Integer getXpGanado() { return xpGanado; }
    public void setXpGanado(Integer xpGanado) { this.xpGanado = xpGanado; }
}
