package practice4;

import java.util.Comparator;

public class NameComparator implements Comparator<Student1> {
    @Override
    public int compare(Student1 a, Student1 b) {
        return a.name.compareTo(b.name);
    }
}