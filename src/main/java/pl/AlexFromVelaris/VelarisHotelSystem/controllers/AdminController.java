package pl.AlexFromVelaris.VelarisHotelSystem.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.KlientDto;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.PokojDto;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.RezerwacjaDto;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.UzytkownikDto;
import pl.AlexFromVelaris.VelarisHotelSystem.service.KlientService;
import pl.AlexFromVelaris.VelarisHotelSystem.service.PokojService;
import pl.AlexFromVelaris.VelarisHotelSystem.service.RezerwacjaService;
import pl.AlexFromVelaris.VelarisHotelSystem.service.UzytkownikService;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final KlientService klientService;
    private final PokojService pokojService;
    private final RezerwacjaService rezerwacjaService;
    private final UzytkownikService uzytkownikService;

    @Autowired
    public AdminController(UzytkownikService uzytkownikService, KlientService  klientService, PokojService pokojService, RezerwacjaService rezerwacjaService) {
        this.uzytkownikService = uzytkownikService;
        this.klientService = klientService;
        this.pokojService = pokojService;
        this.rezerwacjaService = rezerwacjaService;
    }

    @GetMapping("/dashboard")
    public String adminDashboard(Authentication authentication, Model model) {
        model.addAttribute("email", authentication.getName());
        return "admin-dashboard";
    }

    @GetMapping("/users")
    @ResponseBody
    public List<UzytkownikDto> getUsers() {
        return uzytkownikService.GetAll();
    }

    @GetMapping("/clients")
    @ResponseBody
    public List<KlientDto> getClients() {
        return klientService.GetAll();
    }

    @GetMapping("/rooms")
    @ResponseBody
    public List<PokojDto> getRooms() {
        return pokojService.GetAll();
    }

    @GetMapping("/reservations")
    @ResponseBody
    public List<RezerwacjaDto> getReservations() {
        return rezerwacjaService.GetAll();
    }

    @PostMapping("/users")
    public ResponseEntity<String> addUser(@RequestBody UzytkownikDto dto) {
        uzytkownikService.register(dto);
        return ResponseEntity.ok("Użytkownik dodany");
    }

    @PostMapping("/clients")
    public ResponseEntity<String> addClient(@RequestBody KlientDto dto) {
        klientService.Add(dto);
        return ResponseEntity.ok("Klient dodany");
    }

    @PostMapping("/rooms")
    public ResponseEntity<String> addRoom(@RequestBody PokojDto dto) {
        pokojService.Add(dto);
        return ResponseEntity.ok("Pokój dodany");
    }

    @PostMapping("/reservations")
    public ResponseEntity<String> addReservation(@RequestBody RezerwacjaDto dto) {
        rezerwacjaService.Add(dto);
        return ResponseEntity.ok("Rezerwacja dodana");
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<String> updateUser(@RequestBody UzytkownikDto dto, @PathVariable Integer id) {
        uzytkownikService.edit(dto, id);
        return ResponseEntity.ok("Użytkownik zaktualizowany");
    }

    @PutMapping("/clients/{id}")
    public ResponseEntity<String> updateClient(@RequestBody KlientDto dto, @PathVariable Integer id) {
        klientService.Edit(dto, id);
        return ResponseEntity.ok("Klient zaktualizowany");
    }

    @PutMapping("/rooms/{id}")
    public ResponseEntity<String> updateRoom(@RequestBody PokojDto dto, @PathVariable Integer id) {
        pokojService.Edit(dto, id);
        return ResponseEntity.ok("Pokój zaktualizowany");
    }

    @PutMapping("/reservations/{id}")
    public ResponseEntity<String> updateReservation(@RequestBody RezerwacjaDto dto, @PathVariable Integer id) {
        rezerwacjaService.Edit(dto, id);
        return ResponseEntity.ok("Rezerwacja zaktualizowana");
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id) {
        uzytkownikService.Delete(id);
        return ResponseEntity.ok("Użytkownik usunięty");
    }

    @DeleteMapping("/clients/{id}")
    public ResponseEntity<String> deleteClient(@PathVariable Integer id) {
        klientService.Delete(id);
        return ResponseEntity.ok("Klient usunięty");
    }

    @DeleteMapping("/rooms/{id}")
    public ResponseEntity<String> deleteRoom(@PathVariable Integer id) {
        pokojService.Delete(id);
        return ResponseEntity.ok("Pokój usunięty");
    }

    @DeleteMapping("/reservations/{id}")
    public ResponseEntity<String> deleteReservation(@PathVariable Integer id) {
        rezerwacjaService.Delete(id);
        return ResponseEntity.ok("Rezerwacja usunięta");
    }
}