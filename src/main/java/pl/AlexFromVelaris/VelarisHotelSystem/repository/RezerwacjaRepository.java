package pl.AlexFromVelaris.VelarisHotelSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Rezerwacja;

import java.util.List;

public interface RezerwacjaRepository extends JpaRepository<Rezerwacja, Integer> {
    List<Rezerwacja> findByPokojId(Integer roomId);
}
