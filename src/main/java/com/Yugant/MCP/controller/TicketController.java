package com.Yugant.MCP.controller;

import com.Yugant.MCP.model.Ticket;
import com.Yugant.MCP.model.TicketRequest;
import com.Yugant.MCP.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TicketController {
    @Autowired
    private TicketService ticketService;

    @PostMapping("/addTicket")
    public Ticket addTicket(@RequestParam TicketRequest ticketRequest, String username) {
        return ticketService.createTicket(ticketRequest, username);
    }
    @PostMapping("/getTicket")
    public List<Ticket> getTicket(@RequestParam("username") String username) {
        return ticketService.getTicketStatus(username);
    }
}
