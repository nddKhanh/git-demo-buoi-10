package util;

import java.util.List;
import model.Student;

public class StudentUtil {
    private StudentUtil() {
    }

    // Tìm sinh viên theo mã, không có thì trả về null.
    public static Student findById(List<Student> students, String id) {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }
}
