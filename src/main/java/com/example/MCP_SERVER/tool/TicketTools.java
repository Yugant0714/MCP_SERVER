package com.example.MCP_SERVER.tool;

import com.example.MCP_SERVER.model.Ticket;
import com.example.MCP_SERVER.model.TicketRequest;
import com.example.MCP_SERVER.service.TicketService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class TicketTools {

    @Autowired
    private TicketService ticketService;

    // Remove ToolContext, pass username as a direct param
    @Tool(name = "createTicket", description = "Create a support ticket for the currently authenticated user")
    public Ticket createTicket(
            @ToolParam(description = "Details to create a support ticket") String issue,
            @ToolParam(description = "Username of the person raising the ticket") String username) {
        TicketRequest ticketRequest = new TicketRequest(issue, username);
        return ticketService.createTicket(ticketRequest, username);
    }

    @Tool(name = "getTicketStatus", description = "Fetch all open support tickets for the currently authenticated user")
    public List<Ticket> getTicketStatus(
            @ToolParam(description = "Username of the person") String username) {
        return ticketService.getTicketStatus(username);
    }

    @Tool(name = "editTicketStatus", description = "Change the status of the ticket from open to close or close to open")
    public Optional<Ticket> editTicketStatus(@ToolParam Long id){
        return ticketService.editTicketStatus(id);
    }

    @Tool(name = "getCountOfOpenAndClosedTicket", description = "Count the number of OPEN and CLOSED ticket")
    public Map<String, Integer> getCountOfOpenAndClosedTicket(){
        return ticketService.getCountOfOpenAndClosedTicket();
    }

    @Tool(name = "numberOfTicketsAndDescription", description = "Count the number of Tickets and its description for a user")
    public List<String> numberOfTicketsAndDescription(@ToolParam String username){
        return ticketService.numberOfTicketsAndDescription(username);
    }
}
