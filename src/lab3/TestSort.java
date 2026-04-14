package lab3;

public class TestSort {
	public static void main(String[] args) {
        Chocolate[] chocolates = {
                new Chocolate("Twix", 50),
                new Chocolate("Snickers", 70),
                new Chocolate("KitKat", 45)
        };

        Time[] times = {
                new Time(12, 30, 10),
                new Time(8, 15, 5),
                new Time(18, 0, 0)
        };

        Employee[] employees = {
                new Employee("Ali", 400000, new java.util.Date(122, 1, 10), "E1"),
                new Employee("Madi", 700000, new java.util.Date(121, 5, 15), "E2"),
                new Employee("Ayaulym", 500000, new java.util.Date(123, 2, 20), "E3")
        };

        System.out.println("=== Chocolates before sorting ===");
        printArray(chocolates);
        Sort.bubbleSort(chocolates);
        System.out.println("=== Chocolates after sorting ===");
        printArray(chocolates);

        System.out.println("\n=== Times before sorting ===");
        printArray(times);
        Sort.selectionSort(times);
        System.out.println("=== Times after sorting ===");
        printArray(times);

        System.out.println("\n=== Employees before sorting ===");
        printArray(employees);
        Sort.bubbleSort(employees);
        System.out.println("=== Employees after sorting ===");
        printArray(employees);
    }

    public static <T> void printArray(T[] arr) {
        for (T element : arr) {
            System.out.println(element);
        }
    }
}
