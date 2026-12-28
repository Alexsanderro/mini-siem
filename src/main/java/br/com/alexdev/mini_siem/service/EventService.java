package br.com.alexdev.mini_siem.service;

import br.com.alexdev.mini_siem.dto.EventRequest;
import br.com.alexdev.mini_siem.dto.EventResponse;
import br.com.alexdev.mini_siem.model.Event;
import br.com.alexdev.mini_siem.repository.EventRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import java.time.ZoneId;
import java.time.ZonedDateTime;

import java.time.Instant;
import java.util.List;

@Service
public class EventService {

    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    public List<EventResponse> list() {
        return repository.findAll().stream()
                .map(this::converter)
                .toList();
    }

    public EventResponse create(@Valid @RequestBody EventRequest dados, HttpServletRequest request) {
        Event event = new Event();
        event.setTipo(dados.tipo());
        event.setOrigem(dados.origem());
        event.setUsuario(dados.usuario());
        event.setIP(request.getRemoteAddr());
        event.setDataHora(dados.dataHora());
        event.setRecebidoEm(Instant.now());

        return converter(repository.save(event));
    }


    private EventResponse converter(Event e){
        ZonedDateTime local = e.getDataHora().atZone(ZoneId.of("America/Sao_Paulo"));
        return new EventResponse(
                e.getId(), local.toInstant(), e.getOrigem(), e.getTipo(), e.getUsuario()
        );
    }

}
