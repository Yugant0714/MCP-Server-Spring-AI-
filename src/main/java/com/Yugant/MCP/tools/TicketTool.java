package com.Yugant.MCP.tools;

import com.Yugant.MCP.model.Ticket;
import com.Yugant.MCP.model.TicketRequest;
import com.Yugant.MCP.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
//
//@Component
//@RequiredArgsConstructor
//public class TicketTool {
//
////    @Autowired
//    private TicketService  ticketService;
//
//    @Tool(name = "createTicket", description = "Create the support ticket")
//    public Ticket createTicket(
//            @ToolParam(description = "Details to crearte a support ticket")TicketRequest ticketRequest,
//            ToolContext toolContext) {
//        return ticketService.createTicket(ticketRequest, (String)toolContext.getContext().get("username"));
//    }
//    @Tool(name = "getTicketStatus", description = "Fetching the status of the open ticket based on username")
//    public List<Ticket> getTicketStatus(ToolContext toolContext) {
//        return ticketService.getTicketStatus((String) toolContext.getContext().get("username"));
//    }
//}
// TicketTool.java - make fields final for Lombok injection
//@Component
////@RequiredArgsConstructor
//public class TicketTool {
//    @Autowired
//    private TicketService ticketService; // must be final
//
//    @Tool(name = "createTicket", description = "Create a support ticket for the currently authenticated user")
//    public Ticket createTicket(
//            @ToolParam(description = "Details to create a support ticket") TicketRequest ticketRequest,
//            ToolContext toolContext) {
//        return ticketService.createTicket(ticketRequest, (String) toolContext.getContext().get("username"));
//    }
//
//    @Tool(name = "getTicketStatus",
//            description = "Fetch all open support tickets for the currently authenticated user")
//    public List<Ticket> getTicketStatus(ToolContext toolContext) {
//        return ticketService.getTicketStatus((String) toolContext.getContext().get("username"));
//    }
//}
@Component
public class TicketTool {

    @Autowired
    private TicketService ticketService;

    // Remove ToolContext, pass username as a direct param
    @Tool(name = "createTicket", description = "Create a support ticket for the currently authenticated user")
    public Ticket createTicket(
            @ToolParam(description = "Details to create a support ticket") String issue,
            @ToolParam(description = "Username of the person raising the ticket") String username) {
        TicketRequest ticketRequest = new TicketRequest(issue);
        return ticketService.createTicket(ticketRequest, username);
    }

    @Tool(name = "getTicketStatus", description = "Fetch all open support tickets for the currently authenticated user")
    public List<Ticket> getTicketStatus(
            @ToolParam(description = "Username of the person") String username) {
        return ticketService.getTicketStatus(username);
    }
}