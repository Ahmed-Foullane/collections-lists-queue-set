package Lists;

import java.util.ArrayList;
import java.util.List;

public class School {
    private static List<Student> students = new ArrayList<>();
    public static void main(String[] args){
        addStudent(1, "ahmed", 21);
        addStudent(2, "ali", 20);
//        System.out.println(displayTotalStudents());
//        Student newStudentInfo = new Student(2, "ahmed", 33);
//        updateStudent(newStudentInfo);
//        List<Student> newListOfStudents = displayStudentsOlderThenx(22);
//        for (Student s: newListOfStudents){
//            System.out.println(s);
//        }
        System.out.println(searchStudentByName("ali"));
//        removeStudentById(1);
//        displayStudents();
    }

    public static void addStudent(int id, String name, int age){
        Student  student = new Student(id, name, age);
        students.add(student);

    }

    public static void displayStudents(){
        for (Student s: students){
            System.out.println(s);
        }
    }

    public static int displayTotalStudents(){
        return students.size();
    }

    public static List<Student> displayStudentsOlderThenx(int x){
        List<Student> students1 = new ArrayList<>();
        for (Student s: students){
            if (s.getAge() > x){
                students1.add(s);
            }
        }
        return students1;
    }

    public static void updateStudent(Student student){
        for (Student s: students){
            if (s.getName().equals(student.getName())){
//                s.setAge(student.getAge());
//                s.setId(student.getId());
//                s.setName(student.getName());
                s = student;
                return;
            }
        }
    }

    public static void removeStudentById(int id){
        for (Student s: students){
            if (s.getId() == id){
                students.remove(s);
                return;
            }
        }
    }

    public static Student searchStudentByName(String name){
        for (Student s: students){
            if (s.getName().equals(name)){
                return s;
            }
        }
        return null;
    }
}
