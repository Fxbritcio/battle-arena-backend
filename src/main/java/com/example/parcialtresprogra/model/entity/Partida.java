package com.example.parcialtresprogra.model.entity;

import com.example.parcialtresprogra.model.enums.ResultadoPartida;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * Representa una partida jugada por un jugador (identifica al participante,
 * el resultado obtenido y los puntos generados por ese resultado).
 */
@Entity
@Table(name = "partidas")
@Data
@EqualsAndHashCode(exclude = "jugador")
@ToString(exclude = "jugador")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Partida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Jugador que registra/participa en la partida. */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "jugador_id", nullable = false)
    @JsonIgnore
    private Jugador jugador;

    /** Nombre del oponente enfrentado en la partida (identifica al otro participante). */
    @Column(name = "oponente", nullable = false, length = 50)
    private String oponente;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ResultadoPartida resultado;

    @Column(name = "puntos_obtenidos", nullable = false)
    private Integer puntosObtenidos;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @PrePersist
    protected void alCrear() {
        if (fecha == null) {
            fecha = LocalDateTime.now();
        }
    }
}
