import java.util.*;
public class treeset_1 {
    public static void main(String[] args){
        TreeSet<Integer> price = new TreeSet<>();
        price.add(999);
        price.add(1010);
        price.add(1050);
        price.add(890);
        price.add(750);
        price.descendingSet();
        System.out.println(price);
        System.out.println("SMALLEST : " +price.first());
        System.out.println("LARGEST : "+  price.last());
        System.out.println(price.reversed());
    }
}
