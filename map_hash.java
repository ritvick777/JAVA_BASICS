import java.util.*;

public class map_hash {
    public static void main(String[] args){
        Map<Integer,String> std = new HashMap<>();
        std.put(101,"abc");
        std.put(102,"def");
        std.put(103,"ghi");
        std.put(104,"jkl");
        System.out.println(std);
        for(Map.Entry<Integer,String> entry : std.entrySet());
    }
}
