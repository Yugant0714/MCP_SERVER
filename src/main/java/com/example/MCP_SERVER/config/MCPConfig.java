package com.example.MCP_SERVER.config;

import com.example.MCP_SERVER.tool.TicketTools;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class MCPConfig {

    @Bean
    public List<ToolCallback> toolCallbacks(TicketTools ticketTools) {
        return List.of(ToolCallbacks.from(ticketTools));
    }
}
