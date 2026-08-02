package com.example.parcialtresprogra.security;

import com.example.parcialtresprogra.model.entity.Jugador;
import com.example.parcialtresprogra.repository.JugadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final JugadorRepository jugadorRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Jugador jugador = jugadorRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Credenciales incorrectas"));
        return new JugadorPrincipal(jugador);
    }
}
