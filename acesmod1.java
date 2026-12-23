class acesmod {
    private int salary = 30000;
    int age = 21;
    protected String name = "xyz";
    public String dept = "IT";
}
public class acesmod1{
    public static void main(String[] args) {
        acesmod a = new acesmod();
        System.out.println(a.name);
        System.out.println(a.age);
        System.out.println(a.dept);
        
    }
}