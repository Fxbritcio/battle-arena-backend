package com.example.parcialtresprogra.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RankingEntryResponse {
    private Integer posicion;
    private Long jugadorId;
    private String nombreJugador;
    private Integer puntuacion;
    private boolean esUsuarioActual;
    private String fotoPerfilUrl;
}
