class encaps3 {
    private String name;
    private int age;

    public void setname(String name){
        this.name = name;
    }

    public String getname(){
        return name;
    }

    public void setage(int age ){
        this.age = age;
    }

    public int getage(){
        return age;
    }

}
public class getset{
    public static void main(String[] args) {
        encaps3 s1 = new encaps3();
        s1.setname("RITIK");
        s1.setage(88);
        System.out.println("STUDENT NAME; "+ s1.getname());
        System.out.println("STUDENT AGE: " + s1.getage());
    }
}
