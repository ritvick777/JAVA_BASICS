import java.util.*;
public class lhset1 {
    public static void main(String[] args){
        LinkedHashSet<String> course = new LinkedHashSet<>();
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