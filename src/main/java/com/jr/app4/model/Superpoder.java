package com.jr.app4.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "superpoder")
public class Superpoder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private int nivel; // DE 1 A 100
}
