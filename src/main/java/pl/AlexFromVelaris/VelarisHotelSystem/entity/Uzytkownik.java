package pl.AlexFromVelaris.VelarisHotelSystem.entity;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Entity
@Table(name = "uzytkownik")
public class Uzytkownik implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String username; // np. JanKowalski

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password; // zahashowane

    @Enumerated(EnumType.STRING)
    @Column(name = "rola", length = 20)
    private Role rola = Role.CLIENT;
    @OneToOne
    @JoinColumn(name = "klient_id")
    private Klient klient;

    // === UserDetails methods ===
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + rola.name()));
    }

    @Override
    public String getPassword() { return password; }
    @Override
    public String getUsername() { return email; } // logujemy emailem

    @Override
    public boolean isAccountNonExpired() { return true; }
    @Override
    public boolean isAccountNonLocked() { return true; }
    @Override
    public boolean isCredentialsNonExpired() { return true; }
    @Override
    public boolean isEnabled() { return true; }



    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUsernameField() { return username; } // pomocniczy
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public Role getRola() { return rola; }
    public void setRola(Role rola) { this.rola = rola; }
    public Klient getKlient() { return klient; }
    public void setKlient(Klient klient) { this.klient = klient; }
}