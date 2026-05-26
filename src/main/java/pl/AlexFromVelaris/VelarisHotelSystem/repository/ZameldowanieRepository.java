package pl.AlexFromVelaris.VelarisHotelSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Zameldowanie;

public interface ZameldowanieRepository extends JpaRepository<Zameldowanie, Integer> {
}
