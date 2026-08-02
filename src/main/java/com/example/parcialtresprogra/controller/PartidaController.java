package com.example.parcialtresprogra.controller;

import com.example.parcialtresprogra.dto.request.PartidaRequest;
import com.example.parcialtresprogra.dto.response.PartidaResponse;
import com.example.parcialtresprogra.security.JugadorPrincipal;
import com.example.parcialtresprogra.service.PartidaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints protegidos para el registro y consulta de partidas del jugador autenticado.
 */
@RestController
@RequestMapping("/api/partidas")
@RequiredArgsConstructor
public class PartidaController {

    private final PartidaService partidaService;

    /** Registra el resultado de una nueva partida jugada por el jugador autenticado. */
    @PostMapping
    public ResponseEntity<PartidaResponse> registrarResultado(@AuthenticationPrincipal JugadorPrincipal principal,
                                                              @Valid @RequestBody PartidaRequest request) {
        PartidaResponse response = partidaService.registrarResultado(principal.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** Historial de partidas del jugador autenticado, mas recientes primero. */
    @GetMapping("/mias")
    public ResponseEntity<List<PartidaResponse>> obtenerMiHistorial(@AuthenticationPrincipal JugadorPrincipal principal) {
        List<PartidaResponse> historial = partidaService.obtenerHistorial(principal.getId());
        return ResponseEntity.ok(historial);
    }
}

