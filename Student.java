public class Student {
    private String id;
    private String name;
    private String faculty;
    private String className;
    private double gpa;

    public Student(String id, String name, String faculty, String className, double gpa) {
        this.id = id;
        this.name = name;
        this.faculty = faculty;
        this.className = className;
        this.gpa = gpa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getFaculty() {
        return faculty;
    }

    public String getClassName() {
        return className;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return String.format("Student { ID = '%s', name = '%s', faculty = '%s', class = '%s', gpa = %.2f}",
                id, name, faculty, className, gpa);
    }
}



