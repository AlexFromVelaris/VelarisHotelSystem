package pl.AlexFromVelaris.VelarisHotelSystem.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.PokojDto;
import pl.AlexFromVelaris.VelarisHotelSystem.service.PokojService;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class PokojController {

    private final PokojService pokojService;

    public PokojController(PokojService pokojService) {
        this.pokojService=pokojService;
    }

    @GetMapping
    public ResponseEntity<List<PokojDto>> getAllRooms() {
        List<PokojDto> pokoje = pokojService.GetAll();
        return ResponseEntity.ok(pokoje);
    }
}