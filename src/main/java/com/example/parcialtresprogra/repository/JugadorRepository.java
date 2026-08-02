package com.example.parcialtresprogra.repository;

import com.example.parcialtresprogra.model.entity.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JugadorRepository extends JpaRepository<Jugador, Long> {

    Optional<Jugador> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByNombreJugador(String nombreJugador);

    /** Ranking general: jugadores ordenados de mayor a menor puntuacion. */
    List<Jugador> findAllByOrderByPuntuacionDesc();
}
