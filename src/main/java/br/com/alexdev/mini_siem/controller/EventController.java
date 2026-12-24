package br.com.alexdev.mini_siem.controller;

import br.com.alexdev.mini_siem.dto.EventRequest;
import br.com.alexdev.mini_siem.dto.EventResponse;
import br.com.alexdev.mini_siem.model.Event;
import br.com.alexdev.mini_siem.repository.EventRepository;
import br.com.alexdev.mini_siem.service.EventService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventController {

    private final EventService service;

    public EventController(EventService service){
        this.service = service;
    }

    @GetMapping
    public List<EventResponse> list() {
        return service.list();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse create(@RequestBody EventRequest data, HttpServletRequest request){
        return service.create(data, request.getRemoteAddr());
    }
}