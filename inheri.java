class clg {
    String clg_name = "NGP";
    void displayclg(){
        System.out.println("COLLEGE : " + clg_name);
    }
}

class course extends clg{
    String clg_course = "AIDS";
    void displaycourse(){
        System.out.println("COURSE : " + clg_course);
    }
}

class std extends course{
    String name = "ABC";
    void displaystd(){
        System.out.println("STUDENT NAME: " + name);
    }
}

public class inheri{
    public static void main (String[] args){
        std s = new std();
        s.displayclg();
        s.displaycourse();
        s.displaystd();
    }
}
