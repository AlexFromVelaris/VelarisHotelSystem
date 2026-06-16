package pl.AlexFromVelaris.VelarisHotelSystem.service;

import org.springframework.stereotype.Service;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.RezerwacjaDto;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Klient;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Pokoj;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Rezerwacja;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.KlientRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.PokojRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.RezerwacjaRepository;

import java.util.*;

@Service
public class RezerwacjaService {

    private final RezerwacjaRepository repository;
    private final KlientRepository klientRepository;
    private final PokojRepository pokojRepository;

    public RezerwacjaService(RezerwacjaRepository repository, KlientRepository klientRepository, PokojRepository pokojRepository) {
        this.repository = repository;
        this.klientRepository = klientRepository;
        this.pokojRepository = pokojRepository;
    }

    private RezerwacjaDto ToDto(Rezerwacja encja) {
        RezerwacjaDto dto = new RezerwacjaDto();
        dto.setId(encja.getId());
        dto.setDataRozp(encja.getDataRozp());
        dto.setDataWymel(encja.getDataWymel());

        if (encja.getKlient() != null) {
            dto.setKlient(encja.getKlient().GetImie() + " " + encja.getKlient().GetNazwisko());
        }

        if (encja.getPokoj() != null) {
            dto.setPokoj(encja.getPokoj().getId() + "#" + encja.getPokoj().getNazwa());
        }

        return dto;
    }

    public List<RezerwacjaDto> GetAll() {
        return repository.findAll().stream().map(this::ToDto).toList();
    }

    public RezerwacjaDto GetById(Integer id) {
        return repository.findById(id)
                .map(this::ToDto)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono rezerwacji o ID: " + id));
    }

    public List<Date> GetReservedDatesByRoomId(Integer roomId) {
        List<Date> reservedDates = new ArrayList<>();
        List<Rezerwacja> rezerwacje = repository.findByPokojId(roomId);

        for (Rezerwacja rezerwacja : rezerwacje) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(rezerwacja.getDataRozp());

            while (!calendar.getTime().after(rezerwacja.getDataWymel())) {
                reservedDates.add(calendar.getTime());
                calendar.add(Calendar.DATE, 1);
            }
        }
        return reservedDates;
    }

    public List<RezerwacjaDto> getReservationsByCurrentUser(String email) {
        return repository.findAll().stream()
                .filter(r -> r.getKlient() != null && email.equals(r.getKlient().GetEmail()))
                .map(this::ToDto)
                .toList();
    }

    public void cancelReservation(Integer reservationId) {
        if (repository.existsById(reservationId)) {
            repository.deleteById(reservationId);
        }
    }

    public void Add(RezerwacjaDto dto) {
        Rezerwacja encja = new Rezerwacja();

        org.springframework.security.core.Authentication auth =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();

        String emailZalogowanego = (auth != null) ? auth.getName() : null;
        Klient klient = null;

        if (emailZalogowanego != null && !emailZalogowanego.equals("anonymousUser")) {
            klient = klientRepository.findByEmail(emailZalogowanego);
        }

        if (klient == null && dto.getKlient() != null && !dto.getKlient().trim().isEmpty()) {
            String[] names = dto.getKlient().trim().split(" ");
            if (names.length >= 2) {
                klient = klientRepository.findByImieAndNazwisko(names[0], names[1]);
            }
        }

        if (klient == null) {
            throw new IllegalArgumentException("Nie znaleziono klienta.");
        }

        Pokoj pokoj = null;
        if (dto.getPokoj() != null) {
            try {
                int roomId = Integer.parseInt(dto.getPokoj().split("#")[0].trim());
                pokoj = pokojRepository.findById(roomId)
                        .orElseThrow(() -> new IllegalArgumentException("Pokój nie istnieje"));
            } catch (Exception e) {
                throw new IllegalArgumentException("Błędny format pokoju.");
            }
        }

        encja.setKlient(klient);
        encja.setPokoj(pokoj);
        encja.setDataRozp(dto.getDataRozp());
        encja.setDataWymel(dto.getDataWymel());

        repository.save(encja);
    }

    public void Edit(RezerwacjaDto dto, Integer id) {
        Rezerwacja encja = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rezerwacja o ID " + id + " nie istnieje"));

        String[] names = dto.getKlient().split(" ");
        Klient klient = klientRepository.findByImieAndNazwisko(names[0], names[1]);

        if (klient == null) {
            throw new RuntimeException("Klient nie istnieje");
        }

        encja.setKlient(klient);
        encja.setDataRozp(dto.getDataRozp());
        encja.setDataWymel(dto.getDataWymel());

        repository.save(encja);
    }
}