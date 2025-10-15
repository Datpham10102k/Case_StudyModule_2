public class StudentController {
    private StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    public void handleRequest(Request req) {
        String action = req.getAction();

        switch (action.toLowerCase()) {
            case "add":
                handleAdd(req);
                break;
            case "update":
                handleUpdate(req);
                break;
            case "remove":
                handleRemove(req);
                break;
            case "find":
                handleFind(req);
                break;
            default:
                System.out.println("Lệnh không hợp lệ: " + action);
        }
    }

    private void handleAdd(Request req) {
        try {
            Student st = StudentFactory.createStudent(
                    req.getParams().get(0), // id
                    req.getParams().get(1), // name
                    req.getParams().get(2), // faculty
                    req.getParams().get(3), // class
                    Double.parseDouble(req.getParams().get(4)) // GPA
            );
            service.addStudent(st);
            System.out.println("Thêm sinh viên thành công: " + st.getName());
        } catch (Exception e) {
            System.out.println("Lỗi khi thêm sinh viên: " + e.getMessage());
        }
    }

    private void handleUpdate(Request req) {
        try {
            String id = req.getParams().get(0);
            double newGpa = Double.parseDouble(req.getParams().get(1));
            service.updateStudentGpa(id, newGpa);
            System.out.println("Cập nhật điểm thành công cho ID: " + id);
        } catch (Exception e) {
            System.out.println("Lỗi khi cập nhật sinh viên: " + e.getMessage());
        }
    }

    private void handleRemove(Request req) {
        try {
            String id = req.getKeyword();
            service.removeStudent(id);
            System.out.println("Xóa sinh viên thành công: " + id);
        } catch (Exception e) {
            System.out.println("Lỗi khi xóa sinh viên: " + e.getMessage());
        }
    }

    private void handleFind(Request req) {
        try {
            String id = req.getKeyword();
            Student st = service.findStudent(id);
            if (st != null) {
                System.out.println("Tìm thấy sinh viên: " + st);
            } else {
                System.out.println("Không tìm thấy sinh viên có mã: " + id);
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi tìm sinh viên: " + e.getMessage());
        }
    }
}


