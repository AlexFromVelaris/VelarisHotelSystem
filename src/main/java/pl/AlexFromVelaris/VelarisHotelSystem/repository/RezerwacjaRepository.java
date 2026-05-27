package pl.AlexFromVelaris.VelarisHotelSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Rezerwacja;

public interface RezerwacjaRepository extends JpaRepository<Rezerwacja, Integer> {
}
