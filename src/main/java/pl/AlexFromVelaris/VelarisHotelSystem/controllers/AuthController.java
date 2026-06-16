package pl.AlexFromVelaris.VelarisHotelSystem.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pl.AlexFromVelaris.VelarisHotelSystem.dto.UzytkownikDto;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Role;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Uzytkownik;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Klient; // DODANE
import pl.AlexFromVelaris.VelarisHotelSystem.repository.KlientRepository; // DODANE
import pl.AlexFromVelaris.VelarisHotelSystem.service.UzytkownikService;

import java.util.HashMap;
import java.util.Map;

@Controller
public class AuthController {

    private final UzytkownikService uzytkownikService;
    private final KlientRepository klientRepository; // DODANE

    // Zaktualizowany konstruktor
    public AuthController(UzytkownikService uzytkownikService, KlientRepository klientRepository) {
        this.uzytkownikService = uzytkownikService;
        this.klientRepository = klientRepository;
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
            if (uzytkownikService.findByEmail(email).isPresent()) {
                redirectAttributes.addFlashAttribute("error", "Konto z tym emailem już istnieje!");
                return "redirect:/register";
            }

            // 1. Rejestracja Użytkownika systemu
            UzytkownikDto user = new UzytkownikDto();
            user.setEmail(email);
            user.setUsername(username);
            user.setPassword(password);
            user.setRole(Role.CLIENT);

            uzytkownikService.register(user);

            // 2. NOWOŚĆ: Automatyczne tworzenie powiązanej encji Klienta
            Klient klient = new Klient();
            // Jeśli użytkownik nie podał imienia/nazwiska przy rejestracji, używamy fallbacku
            klient.SetImie(firstName != null && !firstName.isEmpty() ? firstName : username);
            klient.SetNazwisko(lastName != null && !lastName.isEmpty() ? lastName : "Użytkownik");
            klient.SetEmail(email);

            klientRepository.save(klient);

            redirectAttributes.addFlashAttribute("success", "Rejestracja przebiegła pomyślnie! Możesz się teraz zalogować.");
            return "redirect:/login";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Błąd rejestracji: " + e.getMessage());
            return "redirect:/register";
        }
    }

    @GetMapping("/api/me")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getCurrentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).build();
        }

        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("email", authentication.getName());
        userInfo.put("authenticated", true);
        return ResponseEntity.ok(userInfo);
    }
}