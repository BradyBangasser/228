import java.util.Collection;
import java.util.Iterator;

public class DoubleLinkedList<E> implements Collection<E> {
    private int size = 0;
    private Node head = null;
    private Node tail = null;

    private class Node {
        public E payload;
        public Node next = null;
        public Node prev = null;

        public Node(E payload) {
            this.payload = payload;
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public boolean contains(Object o) {
        return false;
    }

    @Override
    public Iterator<E> iterator() {
        return null;
    }

    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return null;
    }

    @Override
    public boolean add(E e) {
        Node n = new Node(e);

        if (head == null) {
            head = n;
            tail = n;
            size = 1;
        } else {
            tail.next = n;
            n.prev = tail;
            tail = n;
            size++;
        }

        return true;
    }

    @Override
    public boolean remove(Object o) {
        return false;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        return false;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        return false;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        return false;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        return false;
    }

    @Override
    public void clear() {

    }

    @Override
    public boolean equals(Object o) {
        return false;
    }

    @Override
    public int hashCode() {
        return 0;
    }
}
