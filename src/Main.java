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
        // TODO: In menu, đọc lựa chọn bằng InputUtil.readInt(...)
        // và gọi các method có sẵn bên dưới.
        // Lặp lại cho đến khi người dùng chọn 0.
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
