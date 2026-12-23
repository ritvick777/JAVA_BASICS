public class parameterizedcons {
    String name;
    int age;

    parameterizedcons(String a,int n){
        name = a;
        age = n;
    }

    void dispaly(){
        System.out.println("Student name :" + name);
        System.out.println("Student Age: " + age);
    }

    
    
    public static void main(String[] args){
        parameterizedcons s1 = new parameterizedcons("ABC",20);
        parameterizedcons s2 = new parameterizedcons("DEF", 21);
        s1.dispaly();
        s2.dispaly();
        
    }
}
