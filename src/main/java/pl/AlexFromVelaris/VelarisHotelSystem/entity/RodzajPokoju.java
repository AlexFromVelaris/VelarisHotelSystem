package pl.AlexFromVelaris.VelarisHotelSystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "RodzajPokoju")
public class RodzajPokoju {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    Integer Lozka;

    public Integer GetId(){return this.id;}
    public Integer GetLozka(){return this.Lozka;}

    public void SetId(Integer id){this.id=id;}
    public void SetLozka(Integer Lozka){this.Lozka = Lozka;}
}
