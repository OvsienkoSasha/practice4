package edu.practice.exp3;

import java.util.List;

public class ReportService {
    private final Formatter formatter;

    public ReportService(Formatter formatter) {
        this.formatter = formatter;
    }

    public String report(String title, List<String> lines) {
        return formatter.format(title, lines);
    }
}