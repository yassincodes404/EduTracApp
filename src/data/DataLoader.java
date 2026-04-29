package data;

import entity.Student;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DataLoader {
    private static DataLoader instance;
    private static final String STUDENT_FILE = "src/data/students.csv";

    private DataLoader() {}

    public static DataLoader getInstance() {
        if (instance == null) {
            instance = new DataLoader();
        }
        return instance;
    }

    public List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        Path path = Path.of(STUDENT_FILE);

        if (!Files.exists(path)) {
            System.out.println("No data file found. Starting fresh.");
            return students;
        }

        try {
            List<String> lines = Files.readAllLines(path);

            for (String line : lines) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",", 3);
                if (parts.length < 2) continue;

                String id = parts[0].trim();
                String name = parts[1].trim();

                Map<String, Integer> grades = new LinkedHashMap<>();

                if (parts.length == 3 && !parts[2].trim().isEmpty()) {
                    String[] pairs = parts[2].split(";");

                    for (String pair : pairs) {
                        String[] kv = pair.split("=");
                        if (kv.length == 2) {
                            grades.put(kv[0].trim(), Integer.parseInt(kv[1].trim()));
                        }
                    }
                }

                students.add(new Student(id, name, grades));
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading data file. Starting fresh.");
        }

        return students;
    }

    public void saveStudents(List<Student> students) {
        Path path = Path.of(STUDENT_FILE);

        try {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            try (BufferedWriter writer = Files.newBufferedWriter(path)) {
                for (Student s : students) {
                    String gradesText = s.getGrades().entrySet()
                            .stream()
                            .map(e -> e.getKey() + "=" + e.getValue())
                            .collect(Collectors.joining(";"));

                    writer.write(s.getStudentId() + "," + s.getName() + "," + gradesText);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error saving file: " + e.getMessage());
        }
    }
}