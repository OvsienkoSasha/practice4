package edu.practice.exp3;

import java.util.List;

public class TextFormatter implements Formatter {
    @Override
    public String format(String title, List<String> lines) {
        StringBuilder sb = new StringBuilder(title).append("\n");
        for (String l : lines) {
            sb.append("- ").append(l).append("\n");
        }
        return sb.toString();
    }
}