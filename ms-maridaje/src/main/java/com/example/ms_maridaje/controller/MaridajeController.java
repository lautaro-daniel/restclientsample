package com.example.ms_maridaje.controller;

import com.example.ms_maridaje.dto.BebidaDTO;
import com.example.ms_maridaje.dto.ComidaDTO;
import com.example.ms_maridaje.repo.ComidasApiClient;
import com.example.ms_maridaje.service.MotorMaridaje;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/maridaje")
@RequiredArgsConstructor
public class MaridajeController {
    private final ComidasApiClient comidas;
    private final MotorMaridaje motor;

    @GetMapping("/{idComida}")
    public ResponseEntity<BebidaDTO> sugerirPorId(@PathVariable Integer idComida) {
        ComidaDTO comida = comidas.obtenerPorId(idComida);
        return ResponseEntity.ok(motor.sugerir(comida));
    }

    @PostMapping
    public ResponseEntity<BebidaDTO> sugerirPorBody(@RequestBody ComidaDTO comida) {
        return ResponseEntity.ok(motor.sugerir(comida));
    }
}
