package com.example.parcialtresprogra.service;

import com.example.parcialtresprogra.dto.response.RankingEntryResponse;
import com.example.parcialtresprogra.model.entity.Jugador;
import com.example.parcialtresprogra.repository.JugadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Genera el ranking general de jugadores ordenado por puntuacion descendente.
 */
@Service
@RequiredArgsConstructor
public class RankingService {

    private final JugadorRepository jugadorRepository;

    @Transactional(readOnly = true)
    public List<RankingEntryResponse> obtenerRanking(Long jugadorIdActual) {
        List<Jugador> jugadores = jugadorRepository.findAllByOrderByPuntuacionDesc();

        List<RankingEntryResponse> ranking = new ArrayList<>();
        int posicion = 1;
        for (Jugador jugador : jugadores) {
            ranking.add(RankingEntryResponse.builder()
                    .posicion(posicion)
                    .jugadorId(jugador.getId())
                    .nombreJugador(jugador.getNombreJugador())
                    .puntuacion(jugador.getPuntuacion())
                    .esUsuarioActual(jugador.getId().equals(jugadorIdActual))
                    .fotoPerfilUrl(jugador.getFotoPerfilUrl())
                    .build());
            posicion++;
        }
        return ranking;
    }
}

