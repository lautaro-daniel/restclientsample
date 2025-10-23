package com.example.ms_comidas.controller;
import com.example.ms_comidas.model.Comida;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comidas")
public class ComidaController {

    private static final List<Comida> COMIDAS = List.of(
            new Comida(1, "Pizza Muzza", "PIZZA", false, "SALADO", "MEDIA"),
            new Comida(2, "Sushi", "SUSHI", false, "UMAMI", "BAJA"),
            new Comida(3, "Asado", "ASADO", false, "SALADO", "ALTA"),
            new Comida(4, "Postre", "POSTRE", false, "DULCE", "BAJA")
    );

    @GetMapping
    public List<Comida> listar() {
        return COMIDAS;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comida> obtenerPorId(@PathVariable Integer id) {
        return COMIDAS.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

