package lab3;

public interface MyCollection <E>{
	int size();
    boolean isEmpty();
    boolean contains(E element);
    void add(E element);
    boolean remove(E element);
    void clear();
}
