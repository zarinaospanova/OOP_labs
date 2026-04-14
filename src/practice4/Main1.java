package practice4;
import java.util.*;

public class Main1 {
    public static void main(String[] args) {

        System.out.println("=== Pluggable ===");
        PowerSocket socket = new PowerSocket();
        Iphone phone = new Iphone("iPhone 15");
        socket.charge(phone);

        System.out.println("\n=== Game ===");
        App app = new App();

        Game logic = new LogicGame();
        IGame memory = new MemoryGame();

        app.getStatistics(logic);
        System.out.println();
        app.getStatistics(memory);
        memory.d();

        System.out.println("\n=== Comparable (GPA sort) ===");
        ArrayList<Student1> list = new ArrayList<>();
        list.add(new Student1("Zarina", 3.8));
        list.add(new Student1("Aruzhan", 3.5));
        list.add(new Student1("Dana", 3.9));

        System.out.println("Before: " + list);
        Collections.sort(list);
        System.out.println("After GPA sort: " + list);

        System.out.println("\n=== Comparator (Name sort) ===");
        Collections.sort(list, new NameComparator());
        System.out.println("After name sort: " + list);

        System.out.println("\n=== compareTo example ===");
        String a = "Ali";
        String b = "Zarina";

        System.out.println(a.compareTo(b));

        System.out.println("\n=== Counting sort ===");
        int[] arr = {1,2,3,4,1,1,4,5,2,1};

        int[] count = new int[8];

        for(int i = 0; i < arr.length; i++){
            count[arr[i]]++;
        }

        for(int i = 0; i < count.length; i++){
            while(count[i] > 0){
                System.out.print(i + " ");
                count[i]--;
            }
        }
    }
}