import java.util.*;
public class col_iter_2 {
    public static void main(String[] args){
        ArrayList<String> Students = new ArrayList<>();
        Students.add("A");
        Students.add("B");
        Students.add("C");
        Students.add("D");

        System.out.println(Students);

        ListIterator<String> itr = Students.listIterator();
        while(itr.hasPrevious()){
            System.out.println(itr.previous());
            
        }
    }
}
