package com.example.parcialtresprogra.dto.response;

import com.example.parcialtresprogra.model.enums.ResultadoPartida;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PartidaResponse {
    private Long id;
    private String oponente;
    private ResultadoPartida resultado;
    private Integer puntosObtenidos;
    private LocalDateTime fecha;
}
