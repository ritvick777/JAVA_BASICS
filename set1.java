import java.util.*;
public class set1 {
    public static void main(String[] args){
        HashSet<String> course = new HashSet<>();
        course.add("EEE");
        course.add("AI");
        course.add("COA");
        course.add("EEE");
        course.add("CSE");
        System.out.println(course.contains("COA"));
        System.out.println(course);
        System.out.println(course.size());
    }
    
}
