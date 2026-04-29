package util;

import java.util.List;

public class TableFormatter {
    private static TableFormatter instance;

    private TableFormatter() {}

    public static TableFormatter getInstance() {
        if (instance == null) {
            instance = new TableFormatter();
        }
        return instance;
    }

    public void printTable(String[] headers, List<String[]> rows) {
        int[] colWidths = new int[headers.length];

        // Calculate max width per column
        for (int i = 0; i < headers.length; i++) {
            colWidths[i] = headers[i].length();
        }

        for (String[] row : rows) {
            for (int i = 0; i < row.length; i++) {
                colWidths[i] = Math.max(colWidths[i], row[i].length());
            }
        }

        // Print header separator
        printLine(colWidths);
        printRow(headers, colWidths);
        printLine(colWidths);

        // Print rows
        for (String[] row : rows) {
            printRow(row, colWidths);
        }

        printLine(colWidths);
    }

    private void printLine(int[] colWidths) {
        System.out.print("+");
        for (int width : colWidths) {
            for (int i = 0; i < width + 2; i++) {
                System.out.print("-");
            }
            System.out.print("+");
        }
        System.out.println();
    }

    private void printRow(String[] row, int[] colWidths) {
        System.out.print("|");
        for (int i = 0; i < row.length; i++) {
            System.out.print(" " + padRight(row[i], colWidths[i]) + " |");
        }
        System.out.println();
    }

    private String padRight(String text, int width) {
        return String.format("%-" + width + "s", text);
    }
}