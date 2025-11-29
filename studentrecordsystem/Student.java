
package studentrecordsystem;

public class Student extends Person {
    private String id;
    private double gpa;
    private String department;
    private int year;

    public Student(String id, String firstName, String lastName, double gpa, String department, int year) {
    super(firstName, lastName);  // نرسل الاسم للـ Person
    this.id = id;
    this.gpa = gpa;
    this.department = department;
    this.year = year;
}


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }


    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    @Override
    public String toString() {
        return id + "," + firstName + "," + lastName + "," + gpa + "," + department + "," + year;
    }
    
}
