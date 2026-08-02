package com.example.parcialtresprogra.controller;

import com.example.parcialtresprogra.dto.response.RankingEntryResponse;
import com.example.parcialtresprogra.security.JugadorPrincipal;
import com.example.parcialtresprogra.service.RankingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Endpoint protegido para consultar el ranking general de jugadores.
 */
@RestController
@RequestMapping("/api/ranking")
@RequiredArgsConstructor
public class RankingController {

    private final RankingService rankingService;

    @GetMapping
    public ResponseEntity<List<RankingEntryResponse>> obtenerRanking(@AuthenticationPrincipal JugadorPrincipal principal) {
        List<RankingEntryResponse> ranking = rankingService.obtenerRanking(principal.getId());
        return ResponseEntity.ok(ranking);
    }
}

