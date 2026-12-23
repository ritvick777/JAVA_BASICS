import java.util.Scanner;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber, mark1, mark2, mark3;

    Student(String name, int age, int rollNumber, int mark1, int mark2, int mark3) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        double avg = calculateAverage();
        String grade = avg >= 90 ? "A" : avg >= 75 ? "B" : avg >= 50 ? "C" : "Fail";
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.printf("Average: %.2f%n", avg);
        System.out.println("Grade: " + grade);
    }
}

public class StudentPerformance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        Student s = new Student(name, sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt());
        s.displayDetails();
    }
}
