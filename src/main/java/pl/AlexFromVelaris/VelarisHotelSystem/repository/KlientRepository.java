package pl.AlexFromVelaris.VelarisHotelSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Klient;

public interface KlientRepository extends JpaRepository<Klient, Integer> {
    Klient findByImieAndNazwisko(String imie, String nazwisko);

    Klient findByEmail(String emailZalogowanego);
}
