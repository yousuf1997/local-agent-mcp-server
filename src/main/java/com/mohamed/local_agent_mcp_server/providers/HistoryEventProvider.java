package com.mohamed.local_agent_mcp_server.providers;

import com.mohamed.local_agent_mcp_server.models.HistoryEvent;
import com.mohamed.local_agent_mcp_server.services.HistoryEventService;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class HistoryEventProvider {
    private final HistoryEventService historyEventService;

    public HistoryEventProvider() throws IOException {
        this.historyEventService = new HistoryEventService();
    }


    @McpTool(
        name = "history_event_tool",
        description = """
                This tool provide history event associated with the british india based on the given year.
                Currently this tool holds history event from 1600-1947
            """
    )
    public HistoryEvent historyEventTool(@McpToolParam(description = "The year of historical event") int year) {
        return historyEventService.searchByYear(year);
    }
}
