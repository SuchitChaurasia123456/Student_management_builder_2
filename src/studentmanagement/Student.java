package studentmanagement;

public final class Student {
    private final int id;
    private final String name;
    private final int age;
    private final String course;

    public Student(int id, String name, int age, String course) {
        if (id <= 0) throw new IllegalArgumentException("Student ID must be positive.");
        if (age < 5 || age > 100) throw new IllegalArgumentException("Age must be between 5 and 100.");
        this.id = id;
        this.name = validateText(name, "Name");
        this.age = age;
        this.course = validateText(course, "Course");
    }

    private static String validateText(String value, String label) {
        if (value == null || value.trim().isEmpty())
            throw new IllegalArgumentException(label + " cannot be empty.");
        String cleaned = value.trim();
        if (cleaned.contains("|") || cleaned.contains("\n") || cleaned.contains("\r"))
            throw new IllegalArgumentException(label + " cannot contain | or line breaks.");
        if (cleaned.length() > 100)
            throw new IllegalArgumentException(label + " must be 100 characters or fewer.");
        return cleaned;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCourse() { return course; }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age + " | Course: " + course;
    }
}
