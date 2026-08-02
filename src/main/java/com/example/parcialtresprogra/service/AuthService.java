package com.example.parcialtresprogra.service;

import com.example.parcialtresprogra.dto.request.LoginRequest;
import com.example.parcialtresprogra.dto.request.RegistroRequest;
import com.example.parcialtresprogra.dto.response.AuthResponse;
import com.example.parcialtresprogra.exception.CredencialesInvalidasException;
import com.example.parcialtresprogra.exception.RecursoDuplicadoException;
import com.example.parcialtresprogra.model.entity.Jugador;
import com.example.parcialtresprogra.repository.JugadorRepository;
import com.example.parcialtresprogra.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Logica de autenticacion: registro de nuevos jugadores e inicio de sesion,
 * generando el token JWT que la app Flutter usara en las peticiones siguientes.
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final JugadorRepository jugadorRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public AuthResponse registrar(RegistroRequest request) {
        if (jugadorRepository.existsByUsername(request.getUsername())) {
            throw new RecursoDuplicadoException("El username '" + request.getUsername() + "' ya esta en uso.");
        }
        if (jugadorRepository.existsByNombreJugador(request.getNombreJugador())) {
            throw new RecursoDuplicadoException("El nombre de jugador '" + request.getNombreJugador() + "' ya esta en uso.");
        }

        Jugador jugador = Jugador.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .nombreJugador(request.getNombreJugador())
                .email(request.getEmail())
                .puntuacion(0)
                .build();

        jugador = jugadorRepository.save(jugador);

        String token = jwtUtil.generarToken(jugador.getUsername(), jugador.getId());

        return AuthResponse.builder()
                .token(token)
                .jugadorId(jugador.getId())
                .username(jugador.getUsername())
                .nombreJugador(jugador.getNombreJugador())
                .build();
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        Jugador jugador = jugadorRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new CredencialesInvalidasException("El username o la contrasena no son correctos."));

        if (!passwordEncoder.matches(request.getPassword(), jugador.getPassword())) {
            throw new CredencialesInvalidasException("El username o la contrasena no son correctos.");
        }

        String token = jwtUtil.generarToken(jugador.getUsername(), jugador.getId());

        return AuthResponse.builder()
                .token(token)
                .jugadorId(jugador.getId())
                .username(jugador.getUsername())
                .nombreJugador(jugador.getNombreJugador())
                .build();
    }
}
