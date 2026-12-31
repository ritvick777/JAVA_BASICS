import java.util.*;
class Student implements Comparable<Student>{
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
    public int compareTo(Student s){
        return this.marks - s.marks;
    }
    
}
public class col_iter_sort2 {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "ABC", 90));
        students.add(new Student(102, "DEF", 35));
        students.add(new Student(103, "GHI", 80));
        Collections.sort(students, Collections.reverseOrder());
        System.out.println("Student sorted by marks");
        for (Student s : students){
            System.out.println(s.id+"----"+s.name+"------"+s.marks);
        }

    }
    
}
