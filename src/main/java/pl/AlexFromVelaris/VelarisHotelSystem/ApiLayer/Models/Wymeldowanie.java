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
}
