package com.example.parcialtresprogra.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Informacion de perfil del jugador, incluyendo su posicion actual en el ranking.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JugadorResponse {
    private Long id;
    private String username;
    private String nombreJugador;
    private String email;
    private Integer puntuacion;
    private Integer posicionRanking;
    private Integer totalJugadores;
    private LocalDateTime fechaRegistro;
    private String fotoPerfilUrl;
}
