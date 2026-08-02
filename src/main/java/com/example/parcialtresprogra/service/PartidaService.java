package com.example.parcialtresprogra.service;

import com.example.parcialtresprogra.dto.request.PartidaRequest;
import com.example.parcialtresprogra.dto.response.PartidaResponse;
import com.example.parcialtresprogra.exception.DatosInvalidosException;
import com.example.parcialtresprogra.model.entity.Jugador;
import com.example.parcialtresprogra.model.entity.Partida;
import com.example.parcialtresprogra.model.enums.ResultadoPartida;
import com.example.parcialtresprogra.repository.JugadorRepository;
import com.example.parcialtresprogra.repository.PartidaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Logica de negocio para el registro y consulta de partidas, y para el
 * calculo/actualizacion de la puntuacion del jugador.
 */
@Service
@RequiredArgsConstructor
public class PartidaService {

    private final PartidaRepository partidaRepository;
    private final JugadorRepository jugadorRepository;
    private final JugadorService jugadorService;

    /** Puntos otorgados segun el resultado obtenido en la partida. */
    private static final int PUNTOS_VICTORIA = 30;
    private static final int PUNTOS_EMPATE = 10;
    private static final int PUNTOS_DERROTA = 0;

    @Transactional
    public PartidaResponse registrarResultado(Long jugadorId, PartidaRequest request) {
        Jugador jugador = jugadorService.obtenerEntidadPorId(jugadorId);

        String oponente = request.getOponente() == null ? "" : request.getOponente().trim();
        if (oponente.isEmpty()) {
            throw new DatosInvalidosException("El nombre del oponente no puede estar vacio.");
        }
        if (oponente.equalsIgnoreCase(jugador.getNombreJugador())) {
            throw new DatosInvalidosException("Un jugador no puede registrar una partida contra si mismo.");
        }
        if (request.getResultado() == null) {
            throw new DatosInvalidosException("El resultado de la partida es obligatorio.");
        }

        int puntos = calcularPuntos(request.getResultado());

        Partida partida = Partida.builder()
                .jugador(jugador)
                .oponente(oponente)
                .resultado(request.getResultado())
                .puntosObtenidos(puntos)
                .fecha(LocalDateTime.now())
                .build();

        partida = partidaRepository.save(partida);

        // Actualiza la puntuacion acumulada del jugador.
        jugador.setPuntuacion(jugador.getPuntuacion() + puntos);
        jugadorRepository.save(jugador);

        return mapearAResponse(partida);
    }

    @Transactional(readOnly = true)
    public List<PartidaResponse> obtenerHistorial(Long jugadorId) {
        // Verifica que el jugador exista antes de consultar su historial.
        jugadorService.obtenerEntidadPorId(jugadorId);

        return partidaRepository.findByJugadorIdOrderByFechaDesc(jugadorId)
                .stream()
                .map(this::mapearAResponse)
                .toList();
    }

    private int calcularPuntos(ResultadoPartida resultado) {
        return switch (resultado) {
            case VICTORIA -> PUNTOS_VICTORIA;
            case EMPATE -> PUNTOS_EMPATE;
            case DERROTA -> PUNTOS_DERROTA;
        };
    }

    private PartidaResponse mapearAResponse(Partida partida) {
        return PartidaResponse.builder()
                .id(partida.getId())
                .oponente(partida.getOponente())
                .resultado(partida.getResultado())
                .puntosObtenidos(partida.getPuntosObtenidos())
                .fecha(partida.getFecha())
                .build();
    }
}

