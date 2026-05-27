package pl.AlexFromVelaris.VelarisHotelSystem.dto;

import pl.AlexFromVelaris.VelarisHotelSystem.entity.RodzajPokoju;

public class PokojDto {

    Integer id;
    String nazwa;
    String rodzaj;
    String description;
    Double cena;

    public Integer GetId(){return this.id;}
    public String GetRodzaj(){return this.rodzaj;}
    public String GetNazwa(){return this.nazwa;}
    public String GetDescription(){return this.description;}
    public Double GetCena(){return this.cena;}

    public void SetId(Integer id){this.id=id;}
    public void SetRodzaj(String size){this.rodzaj=size;}
    public void SetDescription(String description){this.description=description;}
    public void SetNazwa(String nazwa){this.nazwa=nazwa;}
    public void SetCena(Double cena){this.cena=cena;}
}
