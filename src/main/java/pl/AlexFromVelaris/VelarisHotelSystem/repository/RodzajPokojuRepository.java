package pl.AlexFromVelaris.VelarisHotelSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.RodzajPokoju;

public interface RodzajPokojuRepository extends JpaRepository<RodzajPokoju, Integer> {
    RodzajPokoju findByNazwa(String nazwa);
}
