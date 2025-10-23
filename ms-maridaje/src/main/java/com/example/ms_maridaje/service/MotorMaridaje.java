package com.example.ms_maridaje.service;

import com.example.ms_maridaje.dto.BebidaDTO;
import com.example.ms_maridaje.dto.ComidaDTO;
import org.springframework.stereotype.Component;

@Component
public class MotorMaridaje {
    public BebidaDTO sugerir(ComidaDTO c) {
        switch (c.getTipo()) {

            case "PIZZA" ->  bebida("Cerveza Lager", "CERVEZA", "Limpia grasa y acompaña masas/quesos suaves");
            case "SUSHI" ->  bebida("Sake / Té verde", "TÉ", "Perfiles limpios que no tapan pescado/arroz");
            case "HAMBURGUESA" -> bebida("Cerveza IPA", "CERVEZA", "Amargor corta grasa alta y resalta tostados");
            case "ASADO" ->  bebida("Malbec", "VINO", "Taninos acompañan carnes rojas y grasas");
            case "PASTA" ->  bebida("Vino Blanco Seco", "VINO", "Acidez acompaña salsas cremosas/queso");
            case "POSTRE" -> bebida("Café o Porto", "REFRESCO", "Dulzor del vino o amargor del café equilibra");
            default -> {}
        }
        if (c.isPicante())
            return bebida("Cerveza de Trigo / Lassi", "CERVEZA", "Baja graduación y cuerpo refrescante calman el picante");
        if ("ALTA".equals(c.getGrasa()))
            return bebida("Agua con gas o IPA suave", "AGUA", "Carbonatación/ligero amargor limpian el paladar");
        if ("DULCE".equals(c.getPerfil()))
            return bebida("Infusión / Café", "TÉ", "El amargor equilibra preparaciones dulces");
        return bebida("Agua con gas", "AGUA", "Siempre combina y limpia el paladar");
    }
    private BebidaDTO bebida(String n, String t, String r) { return new
            BebidaDTO(n, t, r); }
}
