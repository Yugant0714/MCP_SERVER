package com.example.MCP_SERVER.service;
import com.example.MCP_SERVER.model.Ticket;
import com.example.MCP_SERVER.model.TicketRequest;
import com.example.MCP_SERVER.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    public Optional<Ticket> editTicketStatus(Long id) {
        Optional<Ticket> ticket = ticketRepository.findById(id);
        if(ticket.get().getStatus().equalsIgnoreCase("OPEN")) {
            ticket.get().setStatus("CLOSE");
        }
        else {
            ticket.get().setStatus("OPEN");
        }
        ticketRepository.save(ticket.get());
        return ticket;
    }

    public Map<String, Integer> getCountOfOpenAndClosedTicket() {
        List<Ticket> tickets = ticketRepository.findAll();
        Map<String, Integer> map = new HashMap<>();
        int openCount = 0;
        int closedCount = 0;
        for(Ticket ticket : tickets) {
            if(ticket.getStatus().equalsIgnoreCase("OPEN")) {
                openCount++;
            }
            if(ticket.getStatus().equalsIgnoreCase("CLOSE")) {
                closedCount++;
            }
        }
        map.put("openCount", openCount);
        map.put("closedCount", closedCount);
        return map;
    }
}

