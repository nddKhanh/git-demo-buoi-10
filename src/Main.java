import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        showMenu();
    }

    public static void showMenu() {
        // TODO: In menu, đọc lựa chọn và gọi các method có sẵn bên dưới.
        // Lặp lại cho đến khi người dùng chọn 0.
    }

    // ===== CÁC METHOD CÓ SẴN, CHỈ CẦN GỌI =====

    // Đọc một số nguyên, dùng để đọc lựa chọn của người dùng.
    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên.");
            }
        }
    }

    public static void addStudent() {
        String id = readText("Mã sinh viên: ");
        if (findById(id) != null) {
            System.out.println("Mã sinh viên đã tồn tại.");
            return;
        }
        students.add(new Student(id, readText("Họ tên: ")));
        System.out.println("Thêm thành công.");
    }

    public static void updateStudent() {
        Student student = findById(readText("Mã sinh viên cần sửa: "));
        if (student == null) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }
        student.name = readText("Họ tên mới: ");
        System.out.println("Sửa thành công.");
    }

    public static void deleteStudent() {
        Student student = findById(readText("Mã sinh viên cần xóa: "));
        if (student == null) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }
        students.remove(student);
        System.out.println("Xóa thành công.");
    }

    public static void printStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        for (Student student : students) {
            System.out.println(student.id + " - " + student.name);
        }
    }

    // ===== PHẦN HỖ TRỢ, KHÔNG CẦN GỌI TỪ MENU =====

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static Student findById(String id) {
        for (Student student : students) {
            if (student.id.equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }

    private static class Student {
        private final String id;
        private String name;

        private Student(String id, String name) {
            this.id = id;
            this.name = name;
        }
    }
}
