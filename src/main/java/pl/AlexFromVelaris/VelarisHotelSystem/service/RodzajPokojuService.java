package pl.AlexFromVelaris.VelarisHotelSystem.service;

import org.springframework.stereotype.Service;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.RodzajPokojuDto;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.RodzajPokoju;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.RodzajPokojuRepository;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RodzajPokojuService {

    final RodzajPokojuRepository repository;

    public RodzajPokojuService(RodzajPokojuRepository repository)
    {
        this.repository=repository;
    }

    //Mapowanie
    public RodzajPokojuDto ToDto(RodzajPokoju encja)
    {
        RodzajPokojuDto dto = new RodzajPokojuDto();
        dto.SetId(encja.GetId());
        dto.SetNazwa(encja.GetNazwa());
        dto.SetOpis(encja.GetOpis());
        dto.SetlozkaSingle(encja.GetLozkaSingle());
        dto.SetlozkaDouble(encja.GetLozkaDouble());

        return dto;
    }

    //Ściąganie wszystkich
    public List<RodzajPokojuDto> GetAll()
    {
        List<RodzajPokojuDto> Dtos = new ArrayList<RodzajPokojuDto>();
        for (RodzajPokoju encja : repository.findAll())
        {
            Dtos.add(ToDto(encja));
        }
        return Dtos;
    }
    //Ściąganie wg. Id.
    public  RodzajPokojuDto GetById(Integer id)
    {
        Optional<RodzajPokoju> encja = repository.findById(id);
        return ToDto(encja.get());
    }
    //Dodawanie
    public void Add(RodzajPokojuDto dto)
    {
        RodzajPokoju encja = new RodzajPokoju();

        encja.SetNazwa(dto.GetNazwa());
        encja.SetOpis(dto.GetOpis());
        encja.SetlozkaSingle(dto.GetLozkaSingle());
        encja.SetlozkaDouble(dto.GetLozkaDouble());

        repository.save(encja);
    }
    //Edycja
    public void Edit(RodzajPokojuDto dto, Integer id)
    {
        Optional<RodzajPokoju> optionalEncja = repository.findById(id);
        RodzajPokoju encja = optionalEncja.get();

        encja.SetId(dto.GetId());
        encja.SetNazwa(dto.GetNazwa());
        encja.SetOpis(dto.GetOpis());
        encja.SetlozkaSingle(dto.GetLozkaSingle());
        encja.SetlozkaDouble(dto.GetLozkaDouble());

        repository.save(encja);
    }
    //Usuwanie
    public void Delete(Integer id)
    {
        repository.deleteById(id);
    }
}
