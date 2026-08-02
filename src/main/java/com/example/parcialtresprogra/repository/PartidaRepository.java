package com.example.parcialtresprogra.repository;

import com.example.parcialtresprogra.model.entity.Partida;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PartidaRepository extends JpaRepository<Partida, Long> {

    /** Historial de partidas de un jugador, mas recientes primero. */
    List<Partida> findByJugadorIdOrderByFechaDesc(Long jugadorId);
}
