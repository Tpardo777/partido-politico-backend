package com.partido.adapter.database.sql.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "partido_politico")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PartidoPoliticoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 255)
    private String eslogan;

    @Column(length = 100)
    private String presidente;

    @Column(length = 100)
    private String secretario;

    @Column(length = 100)
    private String tesorero;

    @Column(length = 100)
    private String pais;

    @Column(name = "num_presidentes")
    private Integer numPresidentes;

    @Column(name = "num_gobernadores")
    private Integer numGobernadores;

    @Column(name = "num_alcaldes")
    private Integer numAlcaldes;

    @Column(name = "num_concejales")
    private Integer numConcejales;

    @Column(name = "num_congresistas")
    private Integer numCongresistas;
}