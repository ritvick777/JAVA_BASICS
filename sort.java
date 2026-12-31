import java.util.*;
class Employee implements Comparable<Employee>{
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    public int compareTo(Employee s){
        return this.salary - s.salary;
    }
    
}
public class sort {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "ABC", 90000));
        employees.add(new Employee(102, "DEF", 35500));
        employees.add(new Employee(103, "GHI", 80300));
        Collections.sort(employees, Collections.reverseOrder());
        System.out.println("Employee sorted by salary");
        for (Employee s : employees){
            System.out.println(s.id+"----"+s.name+"------"+s.salary);
        }

    }
    
}
