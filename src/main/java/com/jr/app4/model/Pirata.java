package com.jr.app4.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "pirata")
public class Pirata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private double recompensa;

    // MUCHOS PIRATAS -> UN BARCO (FK barco_id)
    @ManyToOne
    @JoinColumn(name = "barco_id")
    private Barco barco;
}
