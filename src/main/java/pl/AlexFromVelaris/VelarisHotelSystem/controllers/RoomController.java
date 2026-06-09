package pl.AlexFromVelaris.VelarisHotelSystem.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rooms") // Dobra praktyka: adresy API zaczynamy od /api
public class RoomController {

    @GetMapping // Metoda GET pod adresem /api/rooms - pobieranie danych
    public List<Map<String, Object>> getRooms() {
        // Na razie zwracamy sztywne dane (mock), zanim zatrudnisz do tego bazę i JPA
        return List.of(
                Map.of("id", 1, "name", "Pokój Jednoosobowy z widokiem", "price", 250, "desc", "Przytulny pokój z widokiem na góry."),
                Map.of("id", 2, "name", "Apartament Królewski", "price", 600, "desc", "Ekskluzywny apartament dla wymagających."),
                Map.of("id", 3, "name", "Pokój Dwuosobowy Standard", "price", 350, "desc", "Komfortowy pokój dla dwojga.")
        );
    }
}