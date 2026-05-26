package pl.AlexFromVelaris.VelarisHotelSystem.ApiLayer.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "Klient")
public class Klient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    String imie;
    String nazwisko;
    String pesel;

    public Integer GetId(){return this.id;}
    public String GetImie(){return this.imie;}
    public String GetNazwisko(){return this.nazwisko;}
    public String GetPesel(){return this.pesel;}

}
