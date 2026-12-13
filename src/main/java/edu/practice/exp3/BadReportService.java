package edu.practice.exp3;

import java.util.List;

public class BadReportService {
    private final TextFormatter formatter = new TextFormatter();

    public String report(String title, List<String> lines) {
        return formatter.format(title, lines);
    }
}