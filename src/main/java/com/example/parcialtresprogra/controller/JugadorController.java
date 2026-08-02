package com.example.parcialtresprogra.controller;

import com.example.parcialtresprogra.dto.response.JugadorResponse;
import com.example.parcialtresprogra.security.JugadorPrincipal;
import com.example.parcialtresprogra.service.JugadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * Endpoints protegidos relacionados con el perfil del jugador autenticado.
 */
@RestController
@RequestMapping("/api/jugadores")
@RequiredArgsConstructor
public class JugadorController {

    private final JugadorService jugadorService;

    /** Perfil del jugador que ha iniciado sesion (identificado a partir del token JWT). */
    @GetMapping("/me")
    public ResponseEntity<JugadorResponse> obtenerMiPerfil(@AuthenticationPrincipal JugadorPrincipal principal) {
        JugadorResponse response = jugadorService.obtenerPerfil(principal.getId());
        return ResponseEntity.ok(response);
    }

    /** Sube/reemplaza la foto de perfil del jugador autenticado. Otros jugadores podran verla (ej. en el ranking). */
    @PostMapping(value = "/me/foto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<JugadorResponse> actualizarFotoPerfil(@AuthenticationPrincipal JugadorPrincipal principal,
                                                                @RequestParam("foto") MultipartFile foto) {
        JugadorResponse response = jugadorService.actualizarFotoPerfil(principal.getId(), foto);
        return ResponseEntity.ok(response);
    }
}

