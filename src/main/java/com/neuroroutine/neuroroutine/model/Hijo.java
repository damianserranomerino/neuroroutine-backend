package com.neuroroutine.neuroroutine.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hijos")
public class Hijo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "usuario_id", nullable = false, unique = true)
    private Usuario usuario;

    @Column(name = "nombre_avatar", length = 50, unique = true)
    private String nombreAvatar;

    @Column(nullable = false)
    private Integer nivel = 1;

    @Column(name = "xp_actual", nullable = false)
    private Integer xpActual = 0;

    @Column(name = "xp_siguiente_nivel", nullable = false)
    private Integer xpSiguienteNivel = 100;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @JsonIgnore
    @OneToMany(mappedBy = "hijo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<JuegoDesbloqueado> juegosDesbloqueados = new ArrayList<>();

    public Hijo() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public String getNombreAvatar() { return nombreAvatar; }
    public void setNombreAvatar(String nombreAvatar) { this.nombreAvatar = nombreAvatar; }

    public Integer getNivel() { return nivel; }
    public void setNivel(Integer nivel) { this.nivel = nivel; }

    public Integer getXpActual() { return xpActual; }
    public void setXpActual(Integer xpActual) { this.xpActual = xpActual; }

    public Integer getXpSiguienteNivel() { return xpSiguienteNivel; }
    public void setXpSiguienteNivel(Integer xpSiguienteNivel) { this.xpSiguienteNivel = xpSiguienteNivel; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public List<JuegoDesbloqueado> getJuegosDesbloqueados() { return juegosDesbloqueados; }
    public void setJuegosDesbloqueados(List<JuegoDesbloqueado> juegosDesbloqueados) { this.juegosDesbloqueados = juegosDesbloqueados; }
}
