package pl.AlexFromVelaris.VelarisHotelSystem.ApiLayer.Models;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "rezerwacje")
public class Rezerwacja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    @ManyToOne
    @JoinColumn(name = "klient_id")
    Klient klient;
    Date dataRozpoczecia;
    Date dataWymeldowania;

    Integer GetId(){return this.id;}
    Klient GetKlient(){return this.klient;}
    Date GetDataRozp(){return this.dataRozpoczecia;}
    Date GetDataWymel(){return this.dataWymeldowania;}

    public void SetId(Integer id){this.id=id;}
    public void SetDataRozp(Date dataRozpoczecia){this.dataRozpoczecia=dataRozpoczecia;}
    public void SetDataWymel(Date dataWymeldowania){this.dataWymeldowania=dataWymeldowania;}
    public void SetKlient(Klient klient){this.klient=klient;}

}
