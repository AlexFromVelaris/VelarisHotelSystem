package pl.AlexFromVelaris.VelarisHotelSystem.ApiLayer.Models;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "Zameldowania")
public class Zameldowanie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    Date dataZameldowania;
    @ManyToOne
    @JoinColumn(name = "rezerwacja_id")
    Rezerwacja rezerwacja;

    public Integer GetId(){return this.id;}
    public Date GetDataZameldowania(){return this.dataZameldowania;}
    public Rezerwacja GetRezerwacja(){return this.rezerwacja;}

    public void SetId(Integer id){this.id=id;}
    public void SetDataZameldowania(Date dataZameldowania){this.dataZameldowania=dataZameldowania;}
    public void SetRezerwacja(Rezerwacja rezerwacja){this.rezerwacja=rezerwacja;}

}
