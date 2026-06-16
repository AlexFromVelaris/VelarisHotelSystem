package pl.AlexFromVelaris.VelarisHotelSystem.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pl.AlexFromVelaris.VelarisHotelSystem.repository.UzytkownikRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UzytkownikRepository repository;

    public CustomUserDetailsService(UzytkownikRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return repository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }
}