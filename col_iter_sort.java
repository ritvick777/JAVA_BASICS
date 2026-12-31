import java.util.*;
public class col_iter_sort {
    public static void main(String[] args){
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(1);
        marks.add(0);
        marks.add(2);
        marks.add(6);
        Collections.sort(marks);
        System.out.println("Ascending order:");
        System.out.println(marks);
        Collections.sort(marks, Collections.reverseOrder());
        System.out.println(marks);
    }
}
