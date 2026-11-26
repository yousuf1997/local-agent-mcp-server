package com.mohamed.local_agent_mcp_server.services;

import com.mohamed.local_agent_mcp_server.models.HistoryEvent;
import com.mohamed.local_agent_mcp_server.providers.HistoryEventProvider;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class HistoryEventService {
    private List<HistoryEvent> historyEvents;
    private ObjectMapper objectMapper;

    public HistoryEventService() throws IOException {
        objectMapper = new ObjectMapper();
        ClassPathResource resource = new ClassPathResource("british_mughal_history_1600_1947.json");
        try (InputStream inputStream = resource.getInputStream()) {
            historyEvents = objectMapper.readValue(
                inputStream,
                new TypeReference<List<HistoryEvent>>() {}
            );
        }
    }

    public HistoryEvent searchByYear(int year) {
        return historyEvents
            .stream()
            .filter(historyEvent -> historyEvent.year() == year)
            .findFirst()
            .orElse(null);
    }
}
