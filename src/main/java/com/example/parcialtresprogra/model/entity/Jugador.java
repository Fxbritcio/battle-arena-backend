package com.example.parcialtresprogra.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa el perfil de un jugador dentro del sistema Battle Arena.
 */
@Entity
@Table(name = "jugadores", uniqueConstraints = {
        @UniqueConstraint(columnNames = "username"),
        @UniqueConstraint(columnNames = "nombre_jugador")
})
@Data
@EqualsAndHashCode(exclude = "partidas")
@ToString(exclude = "partidas")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Usuario utilizado para iniciar sesion. */
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    /** Password almacenado de forma encriptada (BCrypt). Nunca se expone en las respuestas JSON. */
    @Column(nullable = false)
    @JsonIgnore
    private String password;

    /** Identificacion visible del jugador dentro del juego (gamer tag). */
    @Column(name = "nombre_jugador", nullable = false, unique = true, length = 50)
    private String nombreJugador;

    @Column(nullable = false, length = 100)
    private String email;

    /** Puntuacion acumulada a partir de los resultados de sus partidas. */
    @Column(nullable = false)
    @Builder.Default
    private Integer puntuacion = 0;

    @Column(name = "fecha_registro", nullable = false, updatable = false)
    private LocalDateTime fechaRegistro;

    /** URL relativa de la foto de perfil (servida desde /uploads/avatars/...), visible para otros jugadores. */
    @Column(name = "foto_perfil_url", length = 255)
    private String fotoPerfilUrl;

    @OneToMany(mappedBy = "jugador", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @JsonIgnore
    private List<Partida> partidas = new ArrayList<>();

    @PrePersist
    protected void alCrear() {
        if (fechaRegistro == null) {
            fechaRegistro = LocalDateTime.now();
        }
        if (puntuacion == null) {
            puntuacion = 0;
        }
    }
}

