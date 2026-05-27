package pl.AlexFromVelaris.VelarisHotelSystem.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.PokojRepository;
import pl.AlexFromVelaris.VelarisHotelSystem.service.PokojService;

@RestController
@RequestMapping("/api/test")
public class TestController {
    @GetMapping("/db-connection-test")
    public String testDatabaseConnection()
    {
        return "Connection Established";
    }
}
