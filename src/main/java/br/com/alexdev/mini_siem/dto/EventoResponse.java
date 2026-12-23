package br.com.alexdev.mini_siem.dto;

import java.net.InetAddress;
import java.time.LocalDate;
import java.time.LocalTime;

public record EventoResponse(Long id, LocalDate data, LocalTime hora, String origem, String tipo, String usuario
) {
}