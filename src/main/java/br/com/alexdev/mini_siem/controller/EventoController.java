package br.com.alexdev.mini_siem.controller;

import br.com.alexdev.mini_siem.dto.EventoRequest;
import br.com.alexdev.mini_siem.dto.EventoResponse;
import br.com.alexdev.mini_siem.model.Evento;
import br.com.alexdev.mini_siem.repository.EventoRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    private final EventoRepository repository;

    public EventoController(EventoRepository repository){
        this.repository = repository;
    }

    @GetMapping
    public List<EventoResponse> listar() {
        return repository.findAll().stream()
                .map(this::converter)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventoResponse criar(@RequestBody EventoRequest dados, HttpServletRequest request) {
        Evento evento = new Evento();
        evento.setData(dados.data());
        evento.setHora(dados.hora());
        evento.setTipo(dados.tipo());
        evento.setOrigem(dados.origem());
        evento.setUsuario(dados.usuario());
        evento.setIP(request.getRemoteAddr());

        return converter(repository.save(evento));
    }

    private EventoResponse converter(Evento e){
        return new EventoResponse(
                e.getId(), e.getData(), e.getHora(), e.getOrigem(), e.getTipo(), e.getUsuario()
        );
    }
}