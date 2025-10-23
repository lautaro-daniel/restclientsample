package com.example.ms_maridaje.repo;

import com.example.ms_maridaje.dto.ComidaDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class ComidasApiClient {
    private final RestClient comidasClient;

    public ComidaDTO obtenerPorId(Integer id) {
        return comidasClient.get()
                .uri("/api/comidas/{id}", id)
                .retrieve()
                .body(ComidaDTO.class);
    }
}
