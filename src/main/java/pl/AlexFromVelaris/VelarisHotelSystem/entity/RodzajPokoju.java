package pl.AlexFromVelaris.VelarisHotelSystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "RodzajPokoju")
public class RodzajPokoju {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    String nazwa;
    String opis;
    Integer lozkaSingle;
    Integer lozkaDouble;


    public Integer GetId(){return this.id;}
    public String GetNazwa(){return this.nazwa;}
    public String GetOpis(){return this.opis;}
    public Integer GetLozkaSingle(){return this.lozkaSingle;}
    public Integer GetLozkaDouble(){return this.lozkaDouble;}

    public void SetId(Integer id){this.id=id;}
    public void SetNazwa(String nazwa){this.nazwa = nazwa;}
    public void SetOpis(String opis){this.opis = opis;}
    public void SetlozkaSingle(Integer lozkaSingle){this.lozkaSingle = lozkaSingle;}
    public void SetlozkaDouble(Integer lozkaDouble){this.lozkaDouble = lozkaDouble;}
}
