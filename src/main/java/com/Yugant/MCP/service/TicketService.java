package com.Yugant.MCP.service;

import com.Yugant.MCP.model.Ticket;
import com.Yugant.MCP.model.TicketRequest;
import com.Yugant.MCP.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
//@RequiredArgsConstructor
public class TicketService {
    @Autowired
    private TicketRepository ticketRepository;

    public Ticket createTicket(TicketRequest ticketRequest, String username) {
        Ticket ticket = new Ticket();
        ticket.setIssue(ticketRequest.issue());
        ticket.setUsername(username);
        ticket.setStatus("OPEN");
        ticket.setEta(LocalDateTime.now().plusDays(7));
        return ticketRepository.save(ticket);
    }

    public List<Ticket> getTicketStatus(String username) {
        return ticketRepository.findByUsername(username);
    }
}
