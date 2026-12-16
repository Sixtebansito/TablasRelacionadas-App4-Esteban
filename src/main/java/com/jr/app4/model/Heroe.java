package com.jr.app4.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "heroe")
public class Heroe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String alias;
    private String ciudad;

    // MUCHOS HEROES <-> MUCHOS SUPERPODERES (TABLA INTERMEDIA heroe_superpoder)
    @ManyToMany
    @JoinTable(
            name = "heroe_superpoder",
            joinColumns = @JoinColumn(name = "heroe_id"),
            inverseJoinColumns = @JoinColumn(name = "superpoder_id")
    )
    private List<Superpoder> superpoderes = new ArrayList<>();
}
