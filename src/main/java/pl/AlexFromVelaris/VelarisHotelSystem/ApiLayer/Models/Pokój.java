package pl.AlexFromVelaris.VelarisHotelSystem.ApiLayer.Models;


import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.criteria.CriteriaBuilder;

@Entity
@Table(name = "Pokój")
public class Pokój {

    Integer id;
    //1 - jedno łóżko zwykłe, 2 - łóżko kingsize, 3 - 2 łóżka, - 2 łóżka king size, 4 - łóżko queen
    @ManyToOne
    @JoinColumn(name = "rodzaj_id")
    RodzajPokoju rodzaj;
    String description;
    Double cena;

    public RodzajPokoju getRodzaj() {
        return rodzaj;
    }

    public void setRodzaj(RodzajPokoju rodzaj) {
        this.rodzaj = rodzaj;
    }

    public Integer GetId(){return this.id;}
    public RodzajPokoju GetRodzaj(){return this.rodzaj;}
    public String GetDescription(){return this.description;}
    public Double GetCena(){return this.cena;}

    public void SetId(Integer id){this.id=id;}
    public void SetRodzaj(RodzajPokoju size){this.rodzaj=size;}
    public void SetDescription(String description){this.description=description;}
    public void SetCena(Double cena){this.cena=cena;}
}
