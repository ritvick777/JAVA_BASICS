public class string_3 {
    public static void main(String[] args){
        String s1 = "java";
        String s2 = "abc";
        String s3 = "java";
        String s4 = new String ("java");
        String s5 = new String("python");
        String s6 = "JAVA";

        System.out.println(s1==s2);
        System.out.println(s1==s4);
        System.out.println(s1.equals(s4));
        System.out.println(s2.equals(s4));
        System.out.println(s1.equals(s6));
        System.out.println(s1.equalsIgnoreCase(s6));
        System.out.println(s1+s2+s3+s4+s5+s6);

    }
}
