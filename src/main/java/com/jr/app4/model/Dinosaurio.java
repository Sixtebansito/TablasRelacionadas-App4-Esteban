package com.jr.app4.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "dinosaurio")
public class Dinosaurio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private String especie;
    private int peligrosidad; // DE 1 A 10

    // LADO DUEÑO: AQUI ESTA LA FK recinto_id
    @ManyToOne
    @JoinColumn(name = "recinto_id")
    @JsonIgnoreProperties("dinosaurios")
    private Recinto recinto;
}
