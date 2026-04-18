package com.Yugant.MCP.repository;

import com.Yugant.MCP.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByUsername(String username);
}
