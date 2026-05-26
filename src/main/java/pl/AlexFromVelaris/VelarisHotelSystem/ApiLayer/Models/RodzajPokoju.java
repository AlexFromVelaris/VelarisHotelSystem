package pl.AlexFromVelaris.VelarisHotelSystem.ApiLayer.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "RodzajPokoju")
public class RodzajPokoju {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    Integer łóżka;

    public Integer GetId(){return this.id;}
    public Integer GetŁóżka(){return this.łóżka;}

    public void SetId(Integer id){this.id=id;}
    public void SetŁóżka(Integer łóżka){this.łóżka = łóżka;}
}
