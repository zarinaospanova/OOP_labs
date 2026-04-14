package lab3;
import java.util.ArrayList;

public class MyArrayCollection<E> implements MyCollection<E> {
	private ArrayList<E> data = new ArrayList<>();

    @Override
    public int size() {
        return data.size();
    }

    @Override
    public boolean isEmpty() {
        return data.isEmpty();
    }

    @Override
    public boolean contains(E element) {
        return data.contains(element);
    }

    @Override
    public void add(E element) {
        data.add(element);
    }

    @Override
    public boolean remove(E element) {
        return data.remove(element);
    }

    @Override
    public void clear() {
        data.clear();
    }

    @Override
    public String toString() {
        return data.toString();
    }
}
