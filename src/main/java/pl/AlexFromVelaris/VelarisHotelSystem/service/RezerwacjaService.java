package pl.AlexFromVelaris.VelarisHotelSystem.service;

import org.springframework.stereotype.Service;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.RezerwacjaDto;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Klient;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Pokoj;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Rezerwacja;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.KlientRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.PokojRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.RezerwacjaRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RezerwacjaService {

    RezerwacjaRepository repository;
    KlientRepository klientRepository;
    PokojRepository pokojRepository;
    public RezerwacjaService(RezerwacjaRepository repository, KlientRepository klientRepository, PokojRepository pokojRepository)
    {
        this.repository = repository;
        this.klientRepository = klientRepository;
        this.pokojRepository= pokojRepository;
    }

    //Mapping
    RezerwacjaDto ToDto(Rezerwacja encja)
    {
        RezerwacjaDto dto = new RezerwacjaDto();

        dto.SetId(encja.GetId());
        dto.SetDataRozp(encja.GetDataRozp());
        dto.SetDataWymel(encja.GetDataWymel());
        dto.SetKlient(encja.GetKlient().GetImie() + " " + encja.GetKlient().GetNazwisko());
        dto.SetPokoj(encja.getPokoj().GetId()+"#"+encja.getPokoj().GetNazwa());

        return dto;
    }

    //Ściąganie wszystkich
    public List<RezerwacjaDto> GetAll()
    {
        List<RezerwacjaDto> dtos = new ArrayList<RezerwacjaDto>();

        for(Rezerwacja encja : repository.findAll())
        {
            dtos.add(ToDto(encja));
        }

        return dtos;
    }
    //Ściąganie wg. Id
    public RezerwacjaDto GetById(Integer id)
    {
        Optional<Rezerwacja> optionalEncja = repository.findById(id);
        return ToDto(optionalEncja.get());
    }

    //Dodawanie
    public void Add(RezerwacjaDto dto)
    {
        Rezerwacja encja = new Rezerwacja();

        Optional<Klient> optionalKlient = Optional.ofNullable(klientRepository.findByImieAndNazwisko(
                dto.GetKlient().split(" ")[0],
                dto.GetKlient().split(" ")[1]));

        Optional<Pokoj> optionalPokoj = pokojRepository.findById(Integer.parseInt(dto.GetPokoj().split("#")[0]));        encja.SetId(dto.GetId());
        encja.SetKlient(optionalKlient.get());
        encja.SetDataRozp(dto.GetDataRozp());
        encja.SetDataWymel(dto.GetDataWymel());

        repository.save(encja);
    }
    //Edycja
    public void Edit(RezerwacjaDto dto, Integer id)
    {
        Optional<Rezerwacja> optional = repository.findById(id);
        Rezerwacja encja = optional.get();
        Optional<Klient> optionalKlient = Optional.ofNullable(klientRepository.findByImieAndNazwisko(
                dto.GetKlient().split(" ")[0],
                dto.GetKlient().split(" ")[1]
        ));

        encja.SetId(dto.GetId());
        encja.SetKlient(optionalKlient.get());
        encja.SetDataRozp(dto.GetDataRozp());
        encja.SetDataWymel(dto.GetDataWymel());

        repository.save(encja);
    }
    //Usuwanie
    public void Delete(Integer id)
    {
        repository.deleteById(id);
    }
}
