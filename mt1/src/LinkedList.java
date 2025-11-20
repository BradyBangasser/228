import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedList<E> implements Collection<E> {
    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    private class LinkedListIterator implements Iterator<E> {
        Node<E> curs = head;
        Node<E> prev = null;

        @Override
        public boolean hasNext() {
            return curs == null;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            E payload = curs.payload;
            prev = curs;
            curs = curs.next;
            return payload;
        }

        @Override
        public void remove() {
            if (prev == null) {
                throw new IllegalStateException();
            }


        }
    }

    private class Node<E> {
        public final E payload;
        public Node<E> next;

        public Node(E payload) {
            this.payload = payload;
        }
    }

    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(Object o) {
        if (o == null || o.getClass() != this.getClass()) {
            return false;
        }

        Node<E> curs = head;

        while (curs != null) {
            if (curs.payload.equals(o)) return true;
            curs = curs.next;
        }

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
        return false;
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
        head = null;
        tail = null;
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