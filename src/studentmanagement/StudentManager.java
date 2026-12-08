package studentmanagement;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

public final class StudentManager {
    private final StudentFileHandler storage;
    private Map<Integer, Student> students;

    public StudentManager(Path dataFile) throws IOException {
        storage = new StudentFileHandler(dataFile);
        students = storage.load();
    }

    public int count() { return students.size(); }

    public Student searchStudent(int id) { return students.get(id); }

    public Collection<Student> getAllStudents() {
        return Collections.unmodifiableCollection(new ArrayList<>(students.values()));
    }

    public boolean addStudent(Student student) throws IOException {
        if (students.containsKey(student.getId())) return false;
        Map<Integer, Student> updated = new TreeMap<>(students);
        updated.put(student.getId(), student);
        storage.save(updated.values());
        students = updated;
        return true;
    }

    public boolean updateStudent(int id, String name, int age, String course) throws IOException {
        if (!students.containsKey(id)) return false;
        Student replacement = new Student(id, name, age, course);
        Map<Integer, Student> updated = new TreeMap<>(students);
        updated.put(id, replacement);
        storage.save(updated.values());
        students = updated;
        return true;
    }

    public boolean deleteStudent(int id) throws IOException {
        if (!students.containsKey(id)) return false;
        Map<Integer, Student> updated = new TreeMap<>(students);
        updated.remove(id);
        storage.save(updated.values());
        students = updated;
        return true;
    }
}
