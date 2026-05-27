package pl.AlexFromVelaris.VelarisHotelSystem.service;

import org.springframework.stereotype.Service;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.KlientDto;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.PokojDto;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Pokoj;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.RodzajPokoju;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.PokojRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.RodzajPokojuRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PokojService {

    PokojRepository pokojRepository;
    RodzajPokojuRepository rodzajPokojuRepository;

    public PokojService(PokojRepository pokojRepository, RodzajPokojuRepository rodzajPokojuRepository)
    {
        this.pokojRepository=pokojRepository;
        this.rodzajPokojuRepository=rodzajPokojuRepository;
    }

    //Mapping
    public PokojDto ToDto(Pokoj encja)
    {
        PokojDto dto = new PokojDto();

        dto.SetId(encja.GetId());
        dto.SetNazwa(encja.GetNazwa());
        dto.SetDescription(encja.GetDescription());
        dto.SetRodzaj(encja.GetRodzaj().GetNazwa());
        dto.SetCena(encja.GetCena());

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
        Optional<RodzajPokoju> OptionalRodzaj = Optional.ofNullable(rodzajPokojuRepository.findByNazwa(dto.GetRodzaj()));

        encja.SetRodzaj(OptionalRodzaj.get());
        encja.SetCena(dto.GetCena());
        encja.SetNazwa(dto.GetNazwa());
        encja.SetDescription(dto.GetDescription());

        pokojRepository.save(encja);
    }
    //Edycja
    public void Edit(PokojDto dto, Integer id)
    {
        Optional<RodzajPokoju> OptionalRodzaj = Optional.ofNullable(rodzajPokojuRepository.findByNazwa(dto.GetRodzaj()));
        Optional<Pokoj> optionalEncja = pokojRepository.findById(id);
        Pokoj encja = optionalEncja.get();

        encja.SetId(dto.GetId());
        encja.SetCena(dto.GetCena());
        encja.SetNazwa(dto.GetNazwa());
        encja.SetRodzaj(OptionalRodzaj.get());
        encja.SetDescription(dto.GetDescription());

        pokojRepository.save(encja);
    }
    //Usuwanie
    public void Delete(Integer id)
    {
        pokojRepository.deleteById(id);
    }
}
