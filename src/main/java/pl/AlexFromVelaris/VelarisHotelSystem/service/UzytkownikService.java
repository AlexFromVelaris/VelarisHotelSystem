package pl.AlexFromVelaris.VelarisHotelSystem.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Uzytkownik;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.UzytkownikRepository;

import java.util.Optional;

@Service
public class UzytkownikService {

    private final UzytkownikRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UzytkownikService(UzytkownikRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public Uzytkownik register(Uzytkownik user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    public Optional<Uzytkownik> findByEmail(String email) {
        return repository.findByEmail(email);
    }
}