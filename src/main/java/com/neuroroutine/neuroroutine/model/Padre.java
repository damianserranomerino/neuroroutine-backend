package com.neuroroutine.neuroroutine.model;

import jakarta.persistence.*;

@Entity
@Table(name = "padres")
public class Padre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "usuario_id", nullable = false, unique = true)
    private Usuario usuario;

    @Column(length = 20)
    private String telefono;

    @Column(name = "codigo_pin", length = 10)
    private String codigoPin;

    public Padre() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCodigoPin() { return codigoPin; }
    public void setCodigoPin(String codigoPin) { this.codigoPin = codigoPin; }
}
