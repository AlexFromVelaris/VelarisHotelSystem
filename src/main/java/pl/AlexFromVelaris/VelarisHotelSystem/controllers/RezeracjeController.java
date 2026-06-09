package pl.AlexFromVelaris.VelarisHotelSystem.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.RezerwacjaDto;
import pl.AlexFromVelaris.VelarisHotelSystem.service.RezerwacjaService;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class RezeracjeController {

    private final RezerwacjaService rezerwacjaService;

    public RezeracjeController(RezerwacjaService rezerwacjaService) {
        this.rezerwacjaService = rezerwacjaService;
    }

    @GetMapping("/occupied/{roomId}")
    public ResponseEntity<List<Date>> getOccupiedDates(@PathVariable Integer roomId) {
        List<Date> occupiedDates = rezerwacjaService.GetReservedDatesByRoomId(roomId);
        return ResponseEntity.ok(occupiedDates);
    }

    @PostMapping
    public ResponseEntity<String> createReservation(@RequestBody RezerwacjaDto requestDto) {
        rezerwacjaService.Add(requestDto);
        return ResponseEntity.ok("Rezerwacja została pomyślnie utworzona!");
    }
}