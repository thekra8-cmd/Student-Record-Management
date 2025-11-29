
package studentrecordsystem;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


public class FileHandler {
    
    // حفظ الطلاب في ملف CSV
    public void saveToFile(StudentManager manager, String fileName) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));

        for (Student s : manager.getAllStudents()) {
            writer.write(s.toString());  
            writer.newLine();
        }

        writer.close();
    }

    // تحميل الطلاب من ملف CSV
    public void loadFromFile(StudentManager manager, String fileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(fileName));

        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");

            // استخراج البيانات من السطر
            String id = parts[0];
            String first = parts[1];
            String last = parts[2];
            double gpa = Double.parseDouble(parts[3]);
            String dept = parts[4];
            int year = Integer.parseInt(parts[5]);

            // إنشاء الطالب
            Student s = new Student(id, first, last, gpa, dept, year);

            // إضافته للمدير
            manager.addStudent(s);
        }

        reader.close();
    }
    
}
