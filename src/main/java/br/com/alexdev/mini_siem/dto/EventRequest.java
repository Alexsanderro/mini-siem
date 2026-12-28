package br.com.alexdev.mini_siem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.net.InetAddress;
import java.time.Instant;

public record EventRequest(
        @NotNull(message = "O campo Data e Hora é obrigatorio")
        Instant dataHora,

        @NotBlank(message = "O campo Origem é obrigatorio")
        String origem,

        @NotBlank(message = "O campo Tipo é obrigatorio")
        String tipo,

        @NotBlank(message = "O campo Usuario é obrigatorio")
        String usuario,

        @NotNull(message = "O campo IP é obrigatório")
        InetAddress ip

) {
}