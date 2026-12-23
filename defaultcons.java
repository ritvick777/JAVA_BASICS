public class defaultcons {
    String name;
    int age;


    void dispaly(){
        System.out.println("Student name :" + name);
        System.out.println("Student Age: " + age);
    }

    
    
    public static void main(String[] args){
        defaultcons s1 = new defaultcons();
        s1.dispaly();
        
    }
}

