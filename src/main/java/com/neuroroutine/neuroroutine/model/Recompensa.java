package com.neuroroutine.neuroroutine.model;

import jakarta.persistence.*;

@Entity
@Table(name = "recompensas")
public class Recompensa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "hijo_id", nullable = false)
    private Hijo hijo;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "xp_requerido", nullable = false)
    private Integer xpRequerido;

    @Column(columnDefinition = "tinyint(1) default 1")
    private Boolean activo = true;

    @ManyToOne
    @JoinColumn(name = "creado_por", nullable = false)
    private Usuario creadoPor;

    public Recompensa() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Hijo getHijo() { return hijo; }
    public void setHijo(Hijo hijo) { this.hijo = hijo; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Integer getXpRequerido() { return xpRequerido; }
    public void setXpRequerido(Integer xpRequerido) { this.xpRequerido = xpRequerido; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    public Usuario getCreadoPor() { return creadoPor; }
    public void setCreadoPor(Usuario creadoPor) { this.creadoPor = creadoPor; }
}
