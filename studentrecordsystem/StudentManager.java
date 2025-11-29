
package studentrecordsystem;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    
    private List<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    // إضافة طالب
    public void addStudent(Student s) {
        students.add(s);
    }

    // حذف طالب عن طريق ID
    public boolean removeStudent(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                students.remove(s);
                return true;
            }
        }
        return false;
    }

    // تحديث بيانات طالب
    public boolean updateStudent(String id, Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.set(i, updatedStudent);
                return true;
            }
        }
        return false;
    }

    // البحث عن طالب
    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    // إرجاع كل الطلاب
    public List<Student> getAllStudents() {
        return students;
    }
    
}
