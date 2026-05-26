package pl.AlexFromVelaris.VelarisHotelSystem.ApiLayer.Models;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "Zameldowania")
public class Zameldowanie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    Date dataRezerwacji;
    @ManyToOne
    @JoinColumn(name = "rezerwacja_id")
    Rezerwacja rezerwacja;

}
