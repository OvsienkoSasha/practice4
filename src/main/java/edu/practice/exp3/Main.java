package edu.practice.exp3;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> lines = List.of("Продажі: 120", "Повернення: 5", "Разом: 115");

        System.out.println(new ReportService(new TextFormatter()).report("Звіт", lines));
        System.out.println(new ReportService(new TableFormatter()).report("Звіт", lines));
    }
}