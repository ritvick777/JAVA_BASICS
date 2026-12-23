public class cons2 {
    String name;
    int age;
    String dept;

    cons2(){
        name = "ABC";
        age = 20;
        dept = "cse";
    }

    cons2(String n){
        name = n;
        age = 21;
        dept = "aids";
    }

    cons2(String n , int a){
        name = n;
        age = a;
        dept = "eee";
    }

    cons2(String n , int a, String c ){
        name = n;
        age =  a;
        dept = c;
    }


    void dispaly(){
        System.out.println("Student name :" + name);
        System.out.println("Student Age: " + age);
        System.out.println("DEPARTMENT :" + dept);
    }

    
    
    public static void main(String[] args){
        cons2 s1 = new cons2();
        cons2 s2 = new cons2("DEF");
        cons2 s3 = new cons2("GHI" , 21);
        cons2 s4 = new cons2("JKL" , 22 , "ece");
        s1.dispaly();
        s2.dispaly();
        s3.dispaly();
        s4.dispaly();
        
    }
}


