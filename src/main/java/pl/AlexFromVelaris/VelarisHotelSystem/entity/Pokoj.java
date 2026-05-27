package pl.AlexFromVelaris.VelarisHotelSystem.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "Pokój")
public class Pokoj {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    @ManyToOne
    @JoinColumn(name = "rodzaj_id")
    RodzajPokoju rodzaj;
    String description;
    String nazwa;
    Double cena;

    public Integer GetId(){return this.id;}
    public RodzajPokoju GetRodzaj(){return this.rodzaj;}
    public String GetNazwa(){return this.nazwa;}
    public String GetDescription(){return this.description;}
    public Double GetCena(){return this.cena;}

    public void SetId(Integer id){this.id=id;}
    public void SetRodzaj(RodzajPokoju size){this.rodzaj=size;}
    public void SetNazwa(String nazwa){this.nazwa=nazwa;}
    public void SetDescription(String description){this.description=description;}
    public void SetCena(Double cena){this.cena=cena;}
}
