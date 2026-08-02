package com.example.parcialtresprogra.dto.request;

import com.example.parcialtresprogra.model.enums.ResultadoPartida;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Datos necesarios para registrar el resultado de una partida.
 * Los puntos se calculan en el backend a partir del resultado (no se confia en el cliente).
 */
@Data
public class PartidaRequest {

    @NotBlank(message = "Debes indicar el nombre del oponente")
    private String oponente;

    @NotNull(message = "Debes indicar el resultado de la partida (VICTORIA, DERROTA o EMPATE)")
    private ResultadoPartida resultado;
}
