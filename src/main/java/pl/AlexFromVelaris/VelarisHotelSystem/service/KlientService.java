package pl.AlexFromVelaris.VelarisHotelSystem.service;

import pl.AlexFromVelaris.VelarisHotelSystem.dto.KlientDto;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Klient;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.KlientRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class KlientService {

    KlientRepository repository;

    public KlientService(KlientRepository repository)
    {
        this.repository = repository;
    }

    //Mapping
    public KlientDto ToDto(Klient encja)
    {
        KlientDto dto = new KlientDto();

        dto.SetId(encja.GetId());
        dto.SetImie(encja.GetImie());
        dto.SetNazwisko(encja.GetNazwisko());
        dto.SetPesel(encja.GetPesel());

        return dto;
    }

    //Ściągnaie wszystkich
    public List<KlientDto> GetAll()
    {
        List<KlientDto> dtos = new ArrayList<KlientDto>();
        for (Klient encja : repository.findAll())
        {
            dtos.add(ToDto(encja));
        }
        return dtos;
    }

    //Ściąganie wg. Id
    public KlientDto GetById(Integer id)
    {
        Optional<Klient> optionalencja = repository.findById(id);
        return ToDto(optionalencja.get());
    }

    //Dodawanie
    public void Add(KlientDto dto)
    {
        Klient encja = new Klient();

        encja.SetImie(dto.GetImie());
        encja.SetNazwisko(dto.GetNazwisko());
        encja.SetPesel(dto.GetPesel());

        repository.save(encja);
    }

    //Edycja
    public void Edit(KlientDto dto, Integer id)
    {
        Optional<Klient> optionalEncja = repository.findById(id);
        Klient encja = optionalEncja.get();

        encja.SetId(dto.GetId());
        encja.SetImie(dto.GetImie());
        encja.SetNazwisko(dto.GetNazwisko());
        encja.SetPesel(dto.GetPesel());

        repository.save(encja);
    }

    //Usuwanie
    public void Delete(Integer id)
    {
        repository.deleteById(id);
    }
}
