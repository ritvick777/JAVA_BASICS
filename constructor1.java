public class constructor1{
    String name;
    int age;

    constructor1(){
        name = "Ritvick ";
        age = 20;
    }

    void dispaly(){
        System.out.println("Student name :" + name);
        System.out.println("Student Age: " + age);
    }

    
    
    public static void main(String[] args){
        constructor1 s1 = new constructor1();
        s1.dispaly();
        
    }
}