package studentmanagement;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public final class StudentFileHandler {
    private final Path file;

    public StudentFileHandler(Path file) { this.file = file; }

    public Map<Integer, Student> load() throws IOException {
        Map<Integer, Student> result = new TreeMap<>();
        if (!Files.exists(file)) return result;
        int lineNumber = 0;
        for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
            lineNumber++;
            if (line.trim().isEmpty()) continue;
            String[] parts = line.split("[|]", -1);
            try {
                if (parts.length != 4) throw new IllegalArgumentException("Expected 4 fields");
                Student s = new Student(Integer.parseInt(parts[0]), parts[1],
                        Integer.parseInt(parts[2]), parts[3]);
                if (result.putIfAbsent(s.getId(), s) != null)
                    throw new IllegalArgumentException("Duplicate student ID");
            } catch (IllegalArgumentException ex) {
                throw new IOException("Invalid data at line " + lineNumber + " in " + file + ": " + ex.getMessage(), ex);
            }
        }
        return result;
    }

    public void save(Collection<Student> students) throws IOException {
        Path absolute = file.toAbsolutePath();
        Path parent = absolute.getParent();
        if (parent != null) Files.createDirectories(parent);
        Path temp = Files.createTempFile(parent, "students-", ".tmp");
        try {
            List<String> lines = new ArrayList<>();
            for (Student s : students)
                lines.add(s.getId() + "|" + s.getName() + "|" + s.getAge() + "|" + s.getCourse());
            Files.write(temp, lines, StandardCharsets.UTF_8);
            try {
                Files.move(temp, absolute, StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException ex) {
                Files.move(temp, absolute, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
