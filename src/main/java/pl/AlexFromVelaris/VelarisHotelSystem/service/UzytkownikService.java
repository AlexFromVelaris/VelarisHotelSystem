package pl.AlexFromVelaris.VelarisHotelSystem.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.PokojDto;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.UzytkownikDto;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Pokoj;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Uzytkownik;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.KlientRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.UzytkownikRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UzytkownikService {

    private final KlientRepository klientRepository;
    private final UzytkownikRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UzytkownikDto ToDto(Uzytkownik encja)
    {
        UzytkownikDto dto = new UzytkownikDto();

        dto.setId(encja.getId());
        dto.setUsername(encja.getUsername());
        dto.setEmail(encja.getEmail());
        dto.setRole(encja.getRola());
        dto.setPassword(encja.getPassword());

        // usunięta linia z setKlientId() – encja.getKlient() może być null
        return dto;
    }

    public UzytkownikService(KlientRepository klientRepository,UzytkownikRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.klientRepository = klientRepository;
    }

    public List<UzytkownikDto> GetAll()
    {
        List<UzytkownikDto> dtos = new ArrayList<UzytkownikDto>();

        for(Uzytkownik encja : repository.findAll())
        {
            dtos.add(ToDto(encja));
        }

        return dtos;
    }

    public Uzytkownik register(UzytkownikDto user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        Uzytkownik encja = new Uzytkownik();

        encja.setId(user.getId());
        encja.setKlient(klientRepository.findByEmail(user.getEmail()));
        encja.setEmail(user.getEmail());
        encja.setPassword(user.getPassword());
        encja.setRola(user.getRole());
        encja.setUsername(user.getUsername());

        return repository.save(encja);
    }


    public Uzytkownik edit(UzytkownikDto user, Integer id) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));


        Optional<Uzytkownik> encjaoptional = repository.findById(id);

        Uzytkownik encja = encjaoptional.get();

        encja.setKlient(klientRepository.findByEmail(user.getEmail()));
        encja.setEmail(user.getEmail());
        encja.setPassword(user.getPassword());
        encja.setRola(user.getRole());
        encja.setUsername(user.getUsername());

        return repository.save(encja);
    }

    public Optional<Uzytkownik> findByEmail(String email) {
        return repository.findByEmail(email);
    }
    
    public void Delete(Integer id)
    {
        repository.deleteById(id);
    }
}