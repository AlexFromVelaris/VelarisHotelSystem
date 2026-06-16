package pl.AlexFromVelaris.VelarisHotelSystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Pokój")
public class Pokoj {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String description;
    private String nazwa;
    private Double cena;

    // Standardowe gettery i settery
    public Integer getId() { return this.id; }
    public String getNazwa() { return this.nazwa; }
    public String getDescription() { return this.description; }
    public Double getCena() { return this.cena; }

    public void setId(Integer id) { this.id = id; }
    public void setNazwa(String nazwa) { this.nazwa = nazwa; }
    public void setDescription(String description) { this.description = description; }
    public void setCena(Double cena) { this.cena = cena; }
}