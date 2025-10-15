import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student st) {
        students.add(st);
    }

    public void updateStudentGpa(String id, double newGpa) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                s.setGpa(newGpa);
                return;
            }
        }
        throw new RuntimeException("Không tìm thấy sinh viên có ID: " + id);
    }

    public void removeStudent(String id) {
        students.removeIf(s -> s.getId().equals(id));
    }

    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) return s;
        }
        return null;
    }

    public List<Student> getAllStudents() {
        return students;
    }
}



