package pl.AlexFromVelaris.VelarisHotelSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Uzytkownik;
import java.util.Optional;

public interface UzytkownikRepository extends JpaRepository<Uzytkownik, Integer> {
    Optional<Uzytkownik> findByEmail(String email);
    Optional<Uzytkownik> findByUsername(String username);
}