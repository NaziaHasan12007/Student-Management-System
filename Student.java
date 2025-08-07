package StudentManagementSystem;

public class Student {
    private int studentID;
    private String studentName;
    private String major;

    public Student(int studentID, String studentName, String major) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.major = major;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentMajor() {
        return major;
    }

    @Override
    public String toString() {
        return String.format("Student Name: %s\nStudent ID: %d\nStudent's Major: %s", studentName, studentID, major);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;
        Student other = (Student) obj;
        return this.studentID == other.studentID; 
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(studentID); 
    }
}
