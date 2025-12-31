package com.demo.logging.service;

import com.demo.logging.exception.LogNotFoundException;
import com.demo.logging.model.LogEntry;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LogService {

    private final List<LogEntry> logs = new ArrayList<>();

    // SAVE LOG
    public void save(LogEntry logEntry) {
        logs.add(logEntry);
    }

    // GET INFO LOGS
    public List<LogEntry> getInfoLogs() {
        List<LogEntry> infoLogs = logs.stream()
                .filter(log -> "INFO".equalsIgnoreCase(log.getLevel()))
                .collect(Collectors.toList());

        if (infoLogs.isEmpty()) {
            throw new LogNotFoundException("No INFO logs found");
        }
        return infoLogs;
    }

    // GET ERROR LOGS
    public List<LogEntry> getErrorLogs() {
        List<LogEntry> errorLogs = logs.stream()
                .filter(log -> "ERROR".equalsIgnoreCase(log.getLevel()))
                .collect(Collectors.toList());

        if (errorLogs.isEmpty()) {
            throw new LogNotFoundException("No ERROR logs found");
        }
        return errorLogs;
    }
}
