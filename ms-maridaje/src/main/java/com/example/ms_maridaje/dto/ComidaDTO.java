package com.example.ms_maridaje.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ComidaDTO {
    private Integer id;
    private String nombre;
    private String tipo;

    private boolean picante;
    private String perfil;
    private String grasa;
}
