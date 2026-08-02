package com.example.parcialtresprogra.security;

import com.example.parcialtresprogra.model.entity.Jugador;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Adaptador entre la entidad Jugador y el UserDetails que exige Spring Security.
 */
public class JugadorPrincipal implements UserDetails {

    private final Jugador jugador;

    public JugadorPrincipal(Jugador jugador) {
        this.jugador = jugador;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Long getId() {
        return jugador.getId();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_JUGADOR"));
    }

    @Override
    public String getPassword() {
        return jugador.getPassword();
    }

    @Override
    public String getUsername() {
        return jugador.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}

