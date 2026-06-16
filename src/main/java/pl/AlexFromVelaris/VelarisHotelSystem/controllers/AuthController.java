package pl.AlexFromVelaris.VelarisHotelSystem.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Uzytkownik;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Role;
import pl.AlexFromVelaris.VelarisHotelSystem.service.UzytkownikService;

@Controller
public class AuthController {

    private final UzytkownikService uzytkownikService;

    public AuthController(UzytkownikService uzytkownikService) {
        this.uzytkownikService = uzytkownikService;
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String email,
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            RedirectAttributes redirectAttributes) {

        try {
            Uzytkownik user = new Uzytkownik();
            user.setEmail(email);
            user.setUsername(username);
            user.setPassword(password);
            user.setRola(Role.CLIENT);

            uzytkownikService.register(user);

            redirectAttributes.addFlashAttribute("success", "Rejestracja przebiegła pomyślnie! Możesz się teraz zalogować.");
            return "redirect:/login";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Błąd rejestracji: " + e.getMessage());
            return "redirect:/register";
        }
    }
}