package pl.AlexFromVelaris.VelarisHotelSystem.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.RezerwacjaDto;
import pl.AlexFromVelaris.VelarisHotelSystem.service.RezerwacjaService;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    private final RezerwacjaService rezerwacjaService;

    public UserController(RezerwacjaService rezerwacjaService) {
        this.rezerwacjaService = rezerwacjaService;
    }

    @GetMapping("/dashboard")
    public String userDashboard(Authentication authentication, Model model) {
        String email = authentication.getName(); // email z UserDetails

        List<RezerwacjaDto> mojeRezerwacje = rezerwacjaService.getReservationsByCurrentUser(email);

        model.addAttribute("rezerwacje", mojeRezerwacje);
        model.addAttribute("email", email);

        return "user-dashboard";
    }

    @PostMapping("/cancel-reservation")
    public String cancelReservation(@RequestParam Integer id, Authentication authentication) {
        rezerwacjaService.cancelReservation(id);
        return "redirect:/user/dashboard";
    }
}