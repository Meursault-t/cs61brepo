import java.util.ArrayList;
import java.util.List;
import java.lang.Math;

public class ArrayDeque61B<T> implements Deque61B<T>{
    private T[] items;
    private  int nextFirst;
    private  int nextLast;
    private int size;
    private int capacity;

    public ArrayDeque61B() {
        items = (T[]) new Object[8];
        nextFirst = 0;
        nextLast = 1;
        size = 0;
        capacity = 8;

    }

    @Override
    public void addFirst(T x) {
        //assume items still has empty space
        items[nextFirst] = x;
        if (nextFirst > 0) {
            nextFirst--;
        }
        else {
            nextFirst = capacity - 1;
        }
        size++;
    }

    @Override
    public void addLast(T x) {
        //assume items currently has empty space
        items[nextLast] = x;
        if (nextLast != capacity - 1) {
            nextLast++;
        }
        else {
            nextLast = 0;
        }
        size++;
    }

    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            returnList.add(get(i));
        }
        return returnList;
    }

    @Override
    public boolean isEmpty() {
        if (size == 0) {
            return true;
        }
        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T removeFirst() {
        if (isEmpty()) {
            return null;
        }
        T tmp;
        if (nextFirst == capacity - 1) {
            nextFirst = 0;
            tmp = items[0];
        }
        else {
            nextFirst++;
            tmp = items[nextFirst];
        }
        size--;
        return tmp;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) {
            return null;
        }
        T tmp;
        if (nextLast == 0) {
            nextLast = capacity - 1;
            tmp = items[nextLast];
        }
        else {
            nextLast--;
            tmp = items[nextLast];
        }
        size--;
        return tmp;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        return items[Math.floorMod(nextFirst + 1 + index, capacity)];
    }

    @Override
    public T getRecursive(int index) {
        return null;
    }
}
