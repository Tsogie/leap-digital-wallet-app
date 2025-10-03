package dev.otgon.Leaf_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "journeys")
public class Journey {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}
