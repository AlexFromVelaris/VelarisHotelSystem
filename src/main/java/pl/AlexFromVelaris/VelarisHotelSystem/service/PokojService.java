package pl.AlexFromVelaris.VelarisHotelSystem.service;

import org.springframework.stereotype.Service;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.PokojDto;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Pokoj;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.PokojRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PokojService {

    PokojRepository pokojRepository;

    public PokojService(PokojRepository pokojRepository)
    {
        this.pokojRepository=pokojRepository;
    }

    //Mapping
    public PokojDto ToDto(Pokoj encja)
    {
        PokojDto dto = new PokojDto();

        dto.setId(encja.getId());
        dto.setNazwa(encja.getNazwa());
        dto.setDescription(encja.getDescription());
        dto.setCena(encja.getCena());

        return dto;
    }

    //Ściąganie wszystkich
    public List<PokojDto> GetAll()
    {
        List<PokojDto> dtos = new ArrayList<PokojDto>();

        for(Pokoj encja : pokojRepository.findAll())
        {
            dtos.add(ToDto(encja));
        }

        return dtos;
    }

    //Ściąganie wg. Id
    public PokojDto GetById(Integer id)
    {
        Optional<Pokoj> optionalPokoj = pokojRepository.findById(id);
        return ToDto(optionalPokoj.get());
    }

    //Dodawanie
    public void Add(PokojDto dto)
    {
        Pokoj encja = new Pokoj();

        encja.setCena(dto.getCena());
        encja.setNazwa(dto.getNazwa());
        encja.setDescription(dto.getDescription());

        pokojRepository.save(encja);
    }
    //Edycja
    public void Edit(PokojDto dto, Integer id)
    {
        Optional<Pokoj> optionalEncja = pokojRepository.findById(id);
        Pokoj encja = optionalEncja.get();

        encja.setId(dto.getId());
        encja.setCena(dto.getCena());
        encja.setNazwa(dto.getNazwa());
        encja.setDescription(dto.getDescription());

        pokojRepository.save(encja);
    }
    //Usuwanie
    public void Delete(Integer id)
    {
        pokojRepository.deleteById(id);
    }
}
