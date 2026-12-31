import java.util.*;
public class col_iter_1 {
    public static void main(String[] args){
        ArrayList<String> Students = new ArrayList<>();
        Students.add("A");
        Students.add("B");
        Students.add("C");
        Students.add("D");

        System.out.println(Students);

        Iterator<String> itr = Students.iterator();
        while(itr.hasNext()){
            String name = itr.next();
            if(name.equals("C")){
                itr.remove();
            }
        }
        System.out.println(Students);
    }
}
