package br.com.alexdev.mini_siem.repository;

import br.com.alexdev.mini_siem.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {
}
