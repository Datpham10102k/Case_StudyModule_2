public class                          StudentFactory {
    public static Student createStudent(String id, String name, String faculty, String className, double gpa) {
        return new Student(id, name, faculty, className, gpa);
    }
}



