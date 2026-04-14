package lab3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;


public class TestEmployeeManager {
	public static void main(String[] args) {
        Employee e1 = new Employee("Aruzhan", 500000, new Date(120, 5, 10), "INS-001");
        Employee e2 = new Employee("Dana", 650000, new Date(121, 3, 15), "INS-002");
        Employee e3 = new Employee("Beka", 500000, new Date(119, 1, 20), "INS-003");

        Manager m1 = new Manager("Miras", 900000, new Date(118, 7, 1), "INS-100", 100000);
        Manager m2 = new Manager("Asel", 900000, new Date(117, 4, 12), "INS-101", 150000);

        m1.addEmployee(e1);
        m1.addEmployee(e2);

        System.out.println("=== toString ===");
        System.out.println(e1);
        System.out.println(m1);

        System.out.println("\n=== equals ===");
        Employee e1Copy = e1.clone();
        System.out.println(e1.equals(e1Copy));

        System.out.println("\n=== compareTo ===");
        System.out.println("e1 vs e2: " + e1.compareTo(e2));
        System.out.println("m1 vs m2: " + m1.compareTo(m2));

        System.out.println("\n=== cloning ===");
        Manager clonedManager = m1.clone();
        System.out.println("Original: " + m1);
        System.out.println("Clone:    " + clonedManager);

        System.out.println("\n=== Sorting by Comparable (salary / bonus) ===");
        ArrayList<Employee> list = new ArrayList<>();
        list.add(e1);
        list.add(e2);
        list.add(e3);
        list.add(m1);
        list.add(m2);

        Collections.sort(list);
        for (Employee e : list) {
            System.out.println(e);
        }

        System.out.println("\n=== Sorting by name ===");
        Collections.sort(list, new EmployeeNameComparator());
        for (Employee e : list) {
            System.out.println(e);
        }

        System.out.println("\n=== Sorting by hire date ===");
        Collections.sort(list, new EmployeeHireDateComparator());
        for (Employee e : list) {
            System.out.println(e);
        }
    }
}
