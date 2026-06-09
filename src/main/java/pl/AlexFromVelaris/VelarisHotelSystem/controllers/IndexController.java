package pl.AlexFromVelaris.VelarisHotelSystem.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.PokojDto;
import pl.AlexFromVelaris.VelarisHotelSystem.service.PokojService;

import java.util.List;

@RestController
@RequestMapping("/api/rooms") // Dobra praktyka: adresy API zaczynamy od /api
public class IndexController {

    PokojService pokojService;

    IndexController(PokojService pokojService)
    {
        this.pokojService=pokojService;
    }

    @GetMapping
    public ResponseEntity<List<PokojDto>> getAll(){return ResponseEntity.ok(pokojService.GetAll());}
}