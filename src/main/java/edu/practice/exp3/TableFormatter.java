package edu.practice.exp3;

import java.util.List;

public class TableFormatter implements Formatter {
    @Override
    public String format(String title, List<String> lines) {
        int w = title.length();
        for (String l : lines) {
            w = Math.max(w, l.length());
        }
        String border = "+" + "-".repeat(w + 2) + "+\n";
        StringBuilder sb = new StringBuilder(border);
        sb.append(String.format("| %-" + w + "s |\n", title)).append(border);
        for (String l : lines) {
            sb.append(String.format("| %-" + w + "s |\n", l));
        }
        return sb.append(border).toString();
    }
}