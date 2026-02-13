public class StudentRecord {
    String studentID;
    String name;
    String course;

    public StudentRecord(String studentID, String name, String course) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }
    public static void main(String[] args) {
        StudentRecord student = new StudentRecord("spc 2206", "Abel kihara", "BSc IT");
        student.displayInfo();
    }
}
