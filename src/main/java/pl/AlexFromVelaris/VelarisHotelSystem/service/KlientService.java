package pl.AlexFromVelaris.VelarisHotelSystem.service;

import org.springframework.stereotype.Service;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.KlientDto;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Klient;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.KlientRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class KlientService {

    KlientRepository repository;

    public KlientService(KlientRepository repository)
    {
        this.repository = repository;
    }

    KlientDto ToDto(Klient encja)
    {
        KlientDto dto = new KlientDto();

        dto.setId(encja.GetId());
        dto.setImie(encja.GetImie());
        dto.setNazwisko(encja.GetNazwisko());
        dto.setEmail(encja.GetEmail());

        return dto;
    }

    public List<KlientDto> GetAll()
    {
        List<KlientDto> dtos = new ArrayList<KlientDto>();
        for (Klient encja : repository.findAll())
        {
            dtos.add(ToDto(encja));
        }
        return dtos;
    }

    public KlientDto GetById(Integer id)
    {
        Optional<Klient> optionalencja = repository.findById(id);
        return ToDto(optionalencja.get());
    }

    public void Add(KlientDto dto)
    {
        Klient encja = new Klient();

        encja.SetImie(dto.getImie());
        encja.SetNazwisko(dto.getNazwisko());
        encja.SetEmail(dto.getEmail());

        repository.save(encja);
    }

    public void Edit(KlientDto dto, Integer id)
    {
        Optional<Klient> optionalEncja = repository.findById(id);
        Klient encja = optionalEncja.get();

        encja.SetId(dto.getId());
        encja.SetImie(dto.getImie());
        encja.SetNazwisko(dto.getNazwisko());
        encja.SetEmail(dto.getEmail());

        repository.save(encja);
    }

    public void Delete(Integer id)
    {
        repository.deleteById(id);
    }
}