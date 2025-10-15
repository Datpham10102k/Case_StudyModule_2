import java.util.*;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        StudentController controller = new StudentController(service);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== CHƯƠNG TRÌNH QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Tìm sinh viên theo ID");
            System.out.println("3. Cập nhật điểm trung bình (GPA)");
            System.out.println("4. Xóa sinh viên theo ID");
            System.out.println("5. Hiển thị toàn bộ danh sách sinh viên");
            System.out.println("0. Thoát chương trình");
            System.out.print("\n=> Nhập lựa chọn của bạn: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> { // Thêm sinh viên
                    System.out.print("Nhập mã SV: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập họ tên: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập khoa: ");
                    String faculty = sc.nextLine();
                    System.out.print("Nhập lớp: ");
                    String className = sc.nextLine();
                    System.out.print("Nhập điểm GPA: ");
                    String gpa = sc.nextLine();

                    controller.handleRequest(new Request(
                            "add",
                            Arrays.asList(id, name, faculty, className, gpa),
                            null
                    ));
                }

                case "2" -> { // Tìm sinh viên
                    System.out.print("Nhập ID cần tìm: ");
                    String id = sc.nextLine();
                    controller.handleRequest(new Request("find", null, id));
                }

                case "3" -> { // Cập nhật điểm
                    System.out.print("Nhập ID cần cập nhật: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập điểm GPA mới: ");
                    String newGpa = sc.nextLine();
                    controller.handleRequest(new Request(
                            "update",
                            Arrays.asList(id, newGpa),
                            null
                    ));
                }

                case "4" -> { // Xóa sinh viên
                    System.out.print("Nhập ID cần xóa: ");
                    String id = sc.nextLine();
                    controller.handleRequest(new Request("remove", null, id));
                }

                case "5" -> { // Hiển thị danh sách
                    System.out.println("\n=== DANH SÁCH SINH VIÊN HIỆN TẠI ===");
                    if (service.getAllStudents().isEmpty()) {
                        System.out.println("(Danh sách trống)");
                    } else {
                        service.getAllStudents().forEach(System.out::println);
                    }
                }

                case "0" -> { // Thoát
                    System.out.println("Đã thoát chương trình.");
                    sc.close();
                    return;
                }

                default -> System.out.println("Lựa chọn không hợp lệ! Vui lòng nhập từ 0 đến 5.");
            }
        }
    }
}
