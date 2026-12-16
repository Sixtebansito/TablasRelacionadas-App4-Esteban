package com.jr.app4.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "recinto")
public class Recinto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private String zona;

    // LADO INVERSO: EL DUEÑO DE LA RELACION ES Dinosaurio.recinto
    @OneToMany(mappedBy = "recinto")
    @JsonIgnoreProperties("recinto")
    private List<Dinosaurio> dinosaurios = new ArrayList<>();
}
