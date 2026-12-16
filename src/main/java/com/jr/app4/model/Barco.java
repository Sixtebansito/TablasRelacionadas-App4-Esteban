package com.jr.app4.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "barco")
public class Barco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private int canones;
}
