package br.com.alexdev.mini_siem.repository;

import br.com.alexdev.mini_siem.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
