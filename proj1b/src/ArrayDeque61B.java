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


    private void resizeUp() {
        T[] originalItems = items;
        items = (T[]) new Object[capacity * 2];
        for (int i = 0; i < size; i++) {
            items[i] = originalItems[Math.floorMod(nextFirst + 1 + i, capacity)];
        }
        capacity = capacity * 2;
        nextFirst = capacity - 1;
        nextLast = size;
    }

    private void resizeDown() {
        T[] originalItems = items;
        items = (T[]) new Object[capacity / 2];
        for (int i = 0; i < size; i++) {
            items[i] = originalItems[Math.floorMod(nextFirst + 1 + i, capacity)];
        }
        capacity = capacity / 2;
        nextFirst = capacity - 1;
        nextLast = size;
    }

    @Override
    public void addFirst(T x) {
        //assume items still has empty space
        if (size == capacity) {
            resizeUp();
        }
        items[nextFirst] = x;
        if (nextFirst > 0) {
            nextFirst--;
        } else {
            nextFirst = capacity - 1;
        }
        size++;
    }

    @Override
    public void addLast(T x) {
        //assume items currently has empty space
        if (size == capacity) {
            resizeUp();
        }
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
        if (size - 1 < capacity * 0.25 && capacity >= 16) {
            resizeDown();
        }
        T tmp;
        if (nextFirst == capacity - 1) {
            nextFirst = 0;
            tmp = items[0];
            items[0] = null;
        }
        else {
            nextFirst++;
            tmp = items[nextFirst];
            items[nextFirst] = null;
        }
        size--;
        return tmp;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) {
            return null;
        }
        if (size < capacity * 0.25 && capacity >= 16) {
            resizeDown();
        }
        T tmp;
        if (nextLast == 0) {
            nextLast = capacity - 1;
            tmp = items[nextLast];
            items[nextLast] = null;
        }
        else {
            nextLast--;
            tmp = items[nextLast];
            items[nextLast] = null;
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
        throw new UnsupportedOperationException("No need to implement getRecursive for proj 1b");
    }
}
