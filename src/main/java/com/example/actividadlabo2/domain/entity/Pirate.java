package com.example.actividadlabo2.domain.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "pirates")
public class Pirate {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;
    private Double bounty;
    private String crew;
    private Boolean isAlive;

    // Constructores
    public Pirate() {}

    // Getters y Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getBounty() { return bounty; }
    public void setBounty(Double bounty) { this.bounty = bounty; }
    public String getCrew() { return crew; }
    public void setCrew(String crew) { this.crew = crew; }
    public Boolean getIsAlive() { return isAlive; }
    public void setIsAlive(Boolean isAlive) { this.isAlive = isAlive; }
}