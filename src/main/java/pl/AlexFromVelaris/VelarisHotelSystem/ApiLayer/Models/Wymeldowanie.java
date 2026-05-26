package pl.AlexFromVelaris.VelarisHotelSystem.ApiLayer.Models;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "Wymeldowania")
public class Wymeldowanie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    Date dataWymeldowania;
    @ManyToOne
    @JoinColumn(name = "rezerwacja_id")
    Rezerwacja rezerwacja;


    public Integer GetId(){return this.id;}
    public Date GetDataWymeldowania(){return this.dataWymeldowania;}
    public Rezerwacja GetRezerwacja(){return this.rezerwacja;}

    public void SetId(Integer id){this.id=id;}
    public void SetDataWymeldowania(Date dataZameldowania){this.dataWymeldowania=dataZameldowania;}
    public void SetRezerwacja(Rezerwacja rezerwacja){this.rezerwacja=rezerwacja;}
}
