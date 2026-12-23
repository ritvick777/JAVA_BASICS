public class cons_this {
    String name;
    int age;

    cons_this(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }

    public static void main(String[] args) {
        cons_this s = new cons_this("ABC", 20);
        s.display();
    }
}

