package com.example.parcialtresprogra.service;

import com.example.parcialtresprogra.dto.response.JugadorResponse;
import com.example.parcialtresprogra.exception.ResourceNotFoundException;
import com.example.parcialtresprogra.model.entity.Jugador;
import com.example.parcialtresprogra.repository.JugadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Gestion del perfil del jugador, incluyendo el calculo de su posicion
 * actual dentro del ranking general.
 */
@Service
@RequiredArgsConstructor
public class JugadorService {

    private final JugadorRepository jugadorRepository;
    private final AlmacenamientoService almacenamientoService;

    @Transactional(readOnly = true)
    public JugadorResponse obtenerPerfil(Long jugadorId) {
        Jugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro el jugador solicitado."));

        List<Jugador> ranking = jugadorRepository.findAllByOrderByPuntuacionDesc();
        int posicion = 1;
        for (Jugador j : ranking) {
            if (j.getId().equals(jugador.getId())) {
                break;
            }
            posicion++;
        }

        return JugadorResponse.builder()
                .id(jugador.getId())
                .username(jugador.getUsername())
                .nombreJugador(jugador.getNombreJugador())
                .email(jugador.getEmail())
                .puntuacion(jugador.getPuntuacion())
                .posicionRanking(posicion)
                .totalJugadores(ranking.size())
                .fechaRegistro(jugador.getFechaRegistro())
                .fotoPerfilUrl(jugador.getFotoPerfilUrl())
                .build();
    }

    @Transactional(readOnly = true)
    public Jugador obtenerEntidadPorId(Long jugadorId) {
        return jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro el jugador solicitado."));
    }

    /** Guarda la nueva foto de perfil del jugador y elimina la anterior (si existia). */
    @Transactional
    public JugadorResponse actualizarFotoPerfil(Long jugadorId, MultipartFile foto) {
        Jugador jugador = obtenerEntidadPorId(jugadorId);

        String fotoAnterior = jugador.getFotoPerfilUrl();
        String nuevaUrl = almacenamientoService.guardarFotoPerfil(foto, jugadorId);

        jugador.setFotoPerfilUrl(nuevaUrl);
        jugadorRepository.save(jugador);

        almacenamientoService.eliminarFotoAnterior(fotoAnterior);

        return obtenerPerfil(jugadorId);
    }
}

