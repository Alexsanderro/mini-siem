package br.com.alexdev.mini_siem.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record EventoRequest(
        LocalDate data,
        LocalTime hora,
        String origem,
        String tipo,
        String usuario
) {
}