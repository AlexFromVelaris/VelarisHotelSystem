package pl.AlexFromVelaris.VelarisHotelSystem.entity;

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
    @ManyToOne
    @JoinColumn(name = "pokoj_id")
    Pokoj pokoj;
    Date dataRozpoczecia;
    Date dataWymeldowania;


    public Integer getId(){return this.id;}
    public Klient getKlient(){return this.klient;}
    public Pokoj getPokoj() {return this.pokoj;}
    public Date getDataRozp(){return this.dataRozpoczecia;}
    public Date getDataWymel(){return this.dataWymeldowania;}

    public void setId(Integer id){this.id=id;}
    public void setPokoj(Pokoj pokoj) {this.pokoj = pokoj;}
    public void setDataRozp(Date dataRozpoczecia){this.dataRozpoczecia=dataRozpoczecia;}
    public void setDataWymel(Date dataWymeldowania){this.dataWymeldowania=dataWymeldowania;}
    public void setKlient(Klient klient){this.klient=klient;}

}
