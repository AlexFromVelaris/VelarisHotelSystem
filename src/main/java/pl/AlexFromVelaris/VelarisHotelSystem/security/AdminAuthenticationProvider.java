package pl.AlexFromVelaris.VelarisHotelSystem.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Role;
import pl.AlexFromVelaris.VelarisHotelSystem.entity.Uzytkownik;

import java.util.ArrayList;
import java.util.List;

@Component
public class AdminAuthenticationProvider implements AuthenticationProvider {

    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AdminAuthenticationProvider(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String email = authentication.getName();
        String password = authentication.getCredentials().toString();

        UserDetails userDetails = loadUserByUsername(email);

        if (passwordEncoder.matches(password, userDetails.getPassword())) {
            List<GrantedAuthority> authorities = new ArrayList<>();
            authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
            return new UsernamePasswordAuthenticationToken(userDetails, password, authorities);
        }

        throw new AuthenticationException("Invalid credentials") {};
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.isAssignableFrom(UsernamePasswordAuthenticationToken.class);
    }

    @Autowired
    private CustomUserDetailsService userDetailsService;

    private UserDetails loadUserByUsername(String email) throws AuthenticationException {
        UserDetails user = userDetailsService.loadUserByUsername(email);
        return user;
    }
}