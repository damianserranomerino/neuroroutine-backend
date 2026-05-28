package com.neuroroutine.neuroroutine.model;

import jakarta.persistence.*;

@Entity
@Table(name = "relaciones")
public class Relacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "psicologo_id")
    private Psicologo psicologo;

    @ManyToOne
    @JoinColumn(name = "padre_id")
    private Padre padre;

    @ManyToOne
    @JoinColumn(name = "hijo_id")
    private Hijo hijo;

    public Relacion() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Psicologo getPsicologo() { return psicologo; }
    public void setPsicologo(Psicologo psicologo) { this.psicologo = psicologo; }

    public Padre getPadre() { return padre; }
    public void setPadre(Padre padre) { this.padre = padre; }

    public Hijo getHijo() { return hijo; }
    public void setHijo(Hijo hijo) { this.hijo = hijo; }
}
