import java.util.ArrayList;
import java.util.List;
import model.Student;
import util.InputUtil;
import util.StudentUtil;

public class Main {
    private static final List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        showMenu();
    }

    public static void showMenu() {
        int choice;
        do {
            System.out.println("=== QUẢN LÝ SINH VIÊN ===");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Sửa sinh viên");
            System.out.println("4. Xóa sinh viên");
            System.out.println("0. Thoát");
            choice = InputUtil.readInt("Chọn: ");
            switch (choice) {
                case 1 -> printStudents();
                case 2 -> addStudent();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 0 -> System.out.println("Tạm biệt!");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 0);
    }

    // ===== CÁC METHOD CÓ SẴN, CHỈ CẦN GỌI =====

    public static void printStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    public static void addStudent() {
        String id = InputUtil.readText("Mã sinh viên: ");
        if (StudentUtil.findById(students, id) != null) {
            System.out.println("Mã sinh viên đã tồn tại.");
            return;
        }
        students.add(new Student(id, InputUtil.readText("Họ tên: ")));
        System.out.println("Thêm thành công.");
    }

    public static void updateStudent() {
        String id = InputUtil.readText("Mã sinh viên cần sửa: ");
        Student student = StudentUtil.findById(students, id);
        if (student == null) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }
        student.setName(InputUtil.readText("Họ tên mới: "));
        System.out.println("Sửa thành công.");
    }

    public static void deleteStudent() {
        String id = InputUtil.readText("Mã sinh viên cần xóa: ");
        Student student = StudentUtil.findById(students, id);
        if (student == null) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }
        students.remove(student);
        System.out.println("Xóa thành công.");
    }
}
