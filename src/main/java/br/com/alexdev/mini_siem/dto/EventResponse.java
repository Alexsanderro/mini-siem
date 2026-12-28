package br.com.alexdev.mini_siem.dto;

import java.net.InetAddress;
import java.time.Instant;

public record EventResponse(Long id, Instant dataHora, String origem, String tipo, String usuario, InetAddress ip, Instant recebidoEm
) {
}