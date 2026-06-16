package pl.AlexFromVelaris.VelarisHotelSystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PokojDto {

    private Integer id;
    private String nazwa;
    private String description;
    private Double cena;

    // Gettery i settery w standardzie Java (małe "get" i "set")
    public Integer getId() { return this.id; }
    public String getNazwa() { return this.nazwa; }
    public String getDescription() { return this.description; }
    public Double getCena() { return this.cena; }

    public void setId(Integer id) { this.id = id; }
    public void setNazwa(String nazwa) { this.nazwa = nazwa; }
    public void setDescription(String description) { this.description = description; }
    public void setCena(Double cena) { this.cena = cena; }
}