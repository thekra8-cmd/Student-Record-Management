package studentrecordsystem;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ReportTask implements Runnable {

    private StudentManager manager;

    public ReportTask(StudentManager manager) {
        this.manager = manager;
    }

    @Override
    public void run() {
        System.out.println("\n[Report] Generating GPA Report...");

        try {
            // ننسخ القائمة حتى ما نعدّل الأصلية
            List<Student> list = manager.getAllStudents();

            // ترتيب حسب GPA من الأكبر إلى الأصغر
            Collections.sort(list, Comparator.comparingDouble(Student::getGpa).reversed());

            System.out.println("\n===== GPA Report (High to Low) =====");
            for (Student s : list) {
                System.out.println(s.getId() + " - " + s.getFirstName() +
                        " " + s.getLastName() + " | GPA: " + s.getGpa());
            }

        } catch (Exception e) {
            System.out.println("[Report Error] " + e.getMessage());
        }
    }
}

