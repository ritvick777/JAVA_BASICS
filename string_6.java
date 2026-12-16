public class string_6 {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println(sb);

        sb.insert(0,"Tanjiro ");
        System.out.println(sb);

        sb.delete(0,7);
        System.out.println(sb);

        sb.replace(0,7,"Tanjiro ");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);

        System.out.println(sb.length());

        System.out.println(sb.capacity());

        System.out.println(sb.charAt(2));

        sb.setCharAt(2,'Q');
        System.out.println(sb.charAt(2));
    }
}
