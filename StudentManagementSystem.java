package StudentManagementSystem;

import java.util.*;
public class StudentManagementSystem {
    public static void main(String args[]){
        List<Student> students = new ArrayList<>();
        Student s1 = new Student(1, "Nazia Hasan", "Software engineering");
        Student s2 = new Student(2, "Mithila Paul", "Software engineering");
        Student s3 = new Student(3, "Arithro Chowdhury", "Software engineering");
        Student s4 = new Student(4, "Nabila Siddiqa", "CSE");
        Student s5 = new Student(5, "Jannatul Ferdaus", "CSE");

        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);
        
        System.out.println("Student list\n");
        for(Student s : students){
            System.out.println(s);
        }

        Student newStudent = new Student(6, "Prottasha Shaha","CSE");
        students.add(2, newStudent);
        System.out.println("Student list after adding new student\n");
        for(Student s : students){
            System.out.println(s);
        }

        students.remove(s5);
        System.out.println("Student list after removeing the 5th student");
        for(Student s : students){
            System.out.println(s);
        }

        Set<Student> courseEnrolled = new HashSet<>();
        courseEnrolled.add(s1);
        courseEnrolled.add(s2);
        courseEnrolled.add(s3);

        boolean wasAdded = courseEnrolled.add(new Student(1, "Nazia Hasan", "Software Engineering")); 
        System.out.println("\nTrying to add duplicate student Nazia Hasan again:");
        System.out.println("Was added? " + wasAdded);

        boolean isEnrolled = courseEnrolled.contains(s2);
        System.out.println("\nIs Mithila Paul enrolled? " + isEnrolled);

        System.out.println("\nEnrolled students in the course (HashSet):");
        for (Student s : courseEnrolled) {
            System.out.println(s);
        }

        Map<Integer, Student> studentHashMap = new HashMap<>();
        for(Student s : students){
            studentHashMap.put(s.getStudentID(), s);
        }
        
        System.out.println("HashMap after adding the key and value");
        for(Map.Entry<Integer, Student> entry : studentHashMap.entrySet()){
            System.out.println("Key: "+entry.getKey()+"\n"+"Value: "+entry.getValue());
        }

        int expectedStudentID = 3;
        Student foundStudent = studentHashMap.get(expectedStudentID);
        System.out.println("Retrieved Student by student ID: \n"+"Student ID number: "+expectedStudentID+"\n"+foundStudent);

    }
}
