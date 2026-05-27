package pl.AlexFromVelaris.VelarisHotelSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Pokoj;

public interface PokojRepository extends JpaRepository<Pokoj, Integer> {
}
