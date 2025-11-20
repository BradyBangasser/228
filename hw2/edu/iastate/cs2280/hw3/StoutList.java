package edu.iastate.cs2280.hw3;

import java.util.AbstractSequentialList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/**
 * Implementation of the list interface based on linked nodes
 * that store multiple items per node.  Rules for adding and removing
 * elements ensure that each node (except possibly the last one)
 * is at least half full.
 *
 * @author Brady Bangasser
 */
public class StoutList<E extends Comparable<? super E>> extends AbstractSequentialList<E> {


    /**
     * Default number of elements that may be stored in each node.
     */
    private static final int DEFAULT_NODESIZE = 4;

    /**
     * Number of elements that can be stored in each node.
     */
    private final int nodeSize;

    /**
     * Dummy node for head.  It should be private but set to public here only
     * for grading purpose.  In practice, you should always make the head of a
     * linked list a private instance variable.
     */
    public Node head;

    /**
     * Dummy node for tail.
     */
    private Node tail;

    /**
     * Number of elements in the list.
     */
    private int size;

    /**
     * Constructs an empty list with the default node size.
     */
    public StoutList() {
        this(DEFAULT_NODESIZE);
    }

    /**
     * Constructs an empty list with the given node size.
     *
     * @param nodeSize number of elements that may be stored in each node, must be
     *                 an even number
     */
    public StoutList(int nodeSize) {
        if (nodeSize <= 0 || nodeSize % 2 != 0) throw new IllegalArgumentException();

        // dummy nodes
        head = new Node();
        tail = new Node();
        head.next = tail;
        tail.previous = head;
        this.nodeSize = nodeSize;
    }

    /**
     * Constructor for grading only.  Fully implemented.
     *
     * @param head
     * @param tail
     * @param nodeSize
     * @param size
     */
    public StoutList(Node head, Node tail, int nodeSize, int size) {
        this.head = head;
        this.tail = tail;
        this.nodeSize = nodeSize;
        this.size = size;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean add(E item) {
        if (item == null) {
            throw new NullPointerException();
        }

        if (tail.previous == head || tail.previous.count == nodeSize) {
            Node n = new Node();
            tail.previous.next = n;
            n.next = tail;
            n.previous = tail.previous;
            tail.previous = n;

            n.addItem(item);
        } else {
            tail.previous.addItem(item);
        }

        return true;
    }

    @Override
    public E[] toArray() {
        E[] arr = (E[]) new Comparable[size];

        Iterator<E> iter = iterator();

        for (int i = 0; iter.hasNext(); i++) {
            arr[i] = iter.next();
        }

        return arr;
    }

    /**
     * This method will find the node location for a logical index
     * @param index logical index
     * @return node index
     */
    private NodeInfo findNodeByLogicalIndex(int index) {
        Node curs = head.next;

        while (curs != tail && index >= 0) {
            index -= curs.count;
            curs = curs.next;
        }

        int offset = index + curs.previous.count;
        Node node = curs.previous;

        return new NodeInfo(node, offset);
    }

    /**
     * add element
     * @param pos index at which the specified element is to be inserted
     * @param item element to be inserted
     */
    @Override
    public void add(int pos, E item) {
        if (pos < 0 || pos > size) {
            throw new IndexOutOfBoundsException();
        }

        NodeInfo no = findNodeByLogicalIndex(pos);
        System.out.println(no.offset);
        if (no.node == head) {
            add(item);
        } else {
            if (no.offset == 0 && no.node.previous.count < nodeSize) {
                no.node.previous.addItem(item);
            } else {
                no.node.addItem(no.offset, item);
            }
        }
    }

    /**
     * Remove element
     * @param pos the index of the element to be removed
     * @return removed element
     */
    @Override
    public E remove(int pos) {
        if (pos < 0 || pos >= size) {
            throw new IndexOutOfBoundsException();
        }

        NodeInfo no = findNodeByLogicalIndex(pos);

        E val = no.node.data[no.offset];
        no.node._removeItem(no.offset);
        return val;
    }




    /**
     * Sort an array arr[] using the insertion sort algorithm in the NON-DECREASING order.
     *
     * @param arr  array storing elements from the list
     * @param comp comparator used in sorting
     */
    private void insertionSort(E[] arr, Comparator<? super E> comp) {
        int i = 1, j;
        E key;

        while (i < arr.length) {
            key = arr[i];
            j = i - 1;

            while (j > -1 && comp.compare(key, arr[j]) < 0) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
            i++;
        }
    }

    /**
     * Sort arr[] using the bubble sort algorithm in the NON-INCREASING order. For a
     * description of bubble sort please refer to Section 6.1 in the project description.
     * You must use the compareTo() method from an implementation of the Comparable
     * interface by the class E or ? super E.
     *
     * @param arr array holding elements from the list
     */
    private void bubbleSort(E[] arr) {
        boolean sorted = false;
        do {
            sorted = false;
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i].compareTo(arr[i + 1]) < 0) {
                    E tmp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = tmp;
                    sorted = true;
                }
            }
        } while (sorted);
    }

    /**
     * Sort all elements in the stout list in the NON-DECREASING order. You may do the following.
     * Traverse the list and copy its elements into an array, deleting every visited node along
     * the way.  Then, sort the array by calling the insertionSort() method.  (Note that sorting
     * efficiency is not a concern for this project.)  Finally, copy all elements from the array
     * back to the stout list, creating new nodes for storage. After sorting, all nodes but
     * (possibly) the last one must be full of elements.
     * <p>
     * Comparator<E> must have been implemented for calling insertionSort().
     */
    public void sort() {
        E[] arr = this.toArray();
        this.head.next = tail;
        this.tail.previous = head;
        size = 0;

        insertionSort(arr, new NDComp());

        this.addAll(Arrays.asList(arr));
    }

    /**
     * Sort all elements in the stout list in the NON-INCREASING order. Call the bubbleSort()
     * method.  After sorting, all but (possibly) the last nodes must be filled with elements.
     * <p>
     * Comparable<? super E> must be implemented for calling bubbleSort().
     */
    public void sortReverse() {
        E[] arr = this.toArray();
        this.head.next = tail;
        this.tail.previous = head;
        size = 0;

        bubbleSort(arr);

        this.addAll(Arrays.asList(arr));
    }

    @Override
    public Iterator<E> iterator() {
        return new StoutIterator();
    }

    public Iterator<E> iterator(int pos) {
        return new StoutIterator(pos);
    }

    @Override
    public ListIterator<E> listIterator() {
        return new StoutListIterator();
    }

    @Override
    public ListIterator<E> listIterator(int index) {
        // TODO Auto-generated method stub
        return new StoutListIterator(index);
    }

    /**
     * Returns a string representation of this list showing
     * the internal structure of the nodes.
     */
    public String toStringInternal() {
        return toStringInternal(null);
    }

    /**
     * Returns a string representation of this list showing the internal
     * structure of the nodes and the position of the iterator.
     *
     * @param iter an iterator for this list
     */
    public String toStringInternal(ListIterator<E> iter) {
        int count = 0;
        int position = -1;
        if (iter != null) {
            position = iter.nextIndex();
        }

        StringBuilder sb = new StringBuilder();
        sb.append('[');
        Node current = head.next;
        while (current != tail) {
            sb.append('(');
            E data = current.data[0];
            if (data == null) {
                sb.append("-");
            } else {
                if (position == count) {
                    sb.append("| ");
                    position = -1;
                }
                sb.append(data.toString());
                ++count;
            }

            for (int i = 1; i < nodeSize; ++i) {
                sb.append(", ");
                data = current.data[i];
                if (data == null) {
                    sb.append("-");
                } else {
                    if (position == count) {
                        sb.append("| ");
                        position = -1;
                    }
                    sb.append(data.toString());
                    ++count;

                    // iterator at end
                    if (position == size && count == size) {
                        sb.append(" |");
                        position = -1;
                    }
                }
            }
            sb.append(')');
            current = current.next;
            if (current != tail)
                sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * This class represents a position in the list
     */
    private class NodeInfo {
        public Node node;
        public int offset;

        /**
         * Constructor
         * @param node The node
         * @param offset Offset within the node
         */
        public NodeInfo(Node node, int offset) {
            this.node = node;
            this.offset = offset;
        }

        /**
         * Calculates the logical offset of the element
         * @return int
         */
        public int calculateIndex() {
            int i = 0;
            Node curs = head.next;

            while (curs != tail && curs != node) {
                i += curs.count;
                curs = curs.next;
            }

            i += offset;
            return i;
        }
    }

    /**
     * Node type for this list.  Each node holds a maximum
     * of nodeSize elements in an array.  Empty slots
     * are null.
     */
    private class Node {
        /**
         * Array of actual data elements.
         */
        // Unchecked warning unavoidable.
        public E[] data;

        /**
         * Link to next node.
         */
        public Node next;

        /**
         * Link to previous node;
         */
        public Node previous;

        /**
         * Index of the next available offset in this node, also
         * equal to the number of elements in this node.
         */
        public int count = 0;

        public Node() {
            count = 0;
            data = (E[]) new Comparable[nodeSize];
        }

        /**
         * Adds an item to this node at the first available offset.
         * Precondition: count < nodeSize
         *
         * @param item element to be added
         */
        void addItem(E item) {
            this._addItem(count, item);
        }

        /**
         * Create and link new node after the current node
         * @return The new node
         */
        Node addNode() {
            if (this == tail) {
                throw new NullPointerException("Tried to add node after previous");
            }
            Node n = new Node();

            n.previous = this;
            n.next = this.next;
            this.next.previous = n;
            this.next = n;

            return n;
        }

        /**
         * Unlink the current node
         */
        void killSelf() {
            if (this == head || this == tail) throw new NoSuchElementException();
            next.previous = previous;
            previous.next = next;
        }

        /**
         * Adds an item to this node at the indicated offset, shifting
         * elements to the right as necessary.
         * <p>
         * Precondition: count < nodeSize
         *
         * @param offset array index at which to put the new element
         * @param item   element to be added
         */

        /**
         * Add Item in the node at an offset
         * @param offset offset
         * @param item thing to add
         */
        void addItem(int offset, E item) {
            _addItem(offset, item);
        }

        /**
         * Helper function for adding nodes
         * @param offset offset
         * @param item item
         * @return position of element
         */
        NodeInfo _addItem(int offset, E item) {
            if (offset > count || offset < 0) {
                throw new IndexOutOfBoundsException(offset);
            }

            if (item == null) {
                throw new NullPointerException();
            }

            if (this == head && next == tail) {
                return addNode()._addItem(0, item);
            }

            if (this == tail && this.previous == head) {
                return previous.addNode()._addItem(0, item);
            }

            if (offset == 0) {
                if (this.previous != head && this.previous.count < nodeSize) {
                    return this.previous._addItem(this.previous.count, item);
                } else if (this == tail) {
                    return addNode()._addItem(0, item);
                }
            }

            if (this.count < nodeSize) {
                for (int i = count; i > offset; i--) {
                    data[i] = data[i - 1];
                }

                data[offset] = item;
                count++;
                size++;
                return new NodeInfo(this, offset);
            }

            Node n = addNode();

            if (n.next == tail && count > nodeSize) {
                throw new NoSuchElementException();
            }

            // split

            int i = count;

            while (i > (nodeSize / 2)) {
                // n._addItem(0, data[i - 1]);
                n.data[(i - (nodeSize / 2)) - 1] = data[i - 1];
                data[i - 1] = null;
                n.count++;
                i--;
            }

            count = i;
            size++;

            if (offset <= (nodeSize / 2)) {
                // return this._addItem(offset, item);

                i = count - 1;

                while (i > offset - 1) {
                    data[i + 1] = data[i];
                    i--;
                }

                data[offset] = item;
                count++;
                return new NodeInfo(this, offset);
            } else {
                i = n.count - 1;

                while (i > offset - (nodeSize / 2) - 1) {
                    n.data[i + 1] = n.data[i];
                    i--;
                }

                n.data[offset - (nodeSize / 2)] = item;
                n.count++;
                return new NodeInfo(n, offset - (nodeSize / 2));
            }
        }

        /**
         * Deletes an element from this node at the indicated offset,
         * shifting elements left as necessary.
         * Precondition: 0 <= offset < count
         *
         * @param offset
         */
        void removeItem(int offset) {
            _removeItem(offset);
        }

        NodeInfo _removeItem(int offset) {
            if (offset < 0 || offset >= count) {
                throw new IndexOutOfBoundsException();
            }

            size--;

            if (count == 1) {
                Node nn = this.previous;
                int ni = this.previous.count;
                killSelf();
                return new NodeInfo(nn, ni);
            }


            for (int i = offset; i < count - 1; i++) {
                this.data[i] = this.data[i + 1];
            }

            this.data[--count] = null;

            if (this.next == tail || count >= nodeSize / 2) {
                return new NodeInfo(this, offset);
            }

            if (this.next.count - 1 > nodeSize / 2) {
                this._addItem(count, this.next.data[0]);
                this.next._removeItem(0);
            } else {
                for (int i = 0; i < this.next.count; i++) {
                    this.addItem(this.next.data[i]);
                    size--;
                }

                this.next.killSelf();
            }
            return new NodeInfo(this, offset);
        }
    }

    /**
     * List iterator for the StoutList data structure
     */
    private class StoutListIterator implements ListIterator<E> {
        // constants you possibly use ...

        // instance variables ...\
        private Node n = null;
        private int i = 0;
        int direction;
        int index;

        /**
         * Default constructor
         */
        public StoutListIterator() {
            n = head;
            i = 0;
            index = 0;
            direction = 0;
        }

        /**
         * Constructor finds node at a given position.
         *
         * @param pos
         */
        public StoutListIterator(int pos) {
            if (pos > size || pos < 0) {
                throw new IndexOutOfBoundsException(pos);
            }

            NodeInfo no = findNodeByLogicalIndex(pos);
            n = no.node;
            i = no.offset;
            index = pos;
            direction = 0;
        }

        /**
         * Check if there is another element in the StoutList
         * @return true if there is
         */
        @Override
        public boolean hasNext() {
            return nextIndex() < size;
        }

        /**
         * Get the next element
         * @return element
         */
        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            if (i >= n.count) {
                n = n.next;
                i = 0;
            }

            E data = n.data[i];

            i++;
            index++;
            direction = 1;

            return data;
        }

        /**
         * Checks if there is a previous element
         * @return true if there is
         */
        @Override
        public boolean hasPrevious() {
            return previousIndex() >= 0;
        }

        /**
         * Get the previous element
         * @return previous element
         */
        @Override
        public E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }

            i--;
            index--;
            direction = -1;

            if (i < 0) {
                n = n.previous;
                i = n.count - 1;
            }

            return n.data[i];
        }

        /**
         * Get the next index
         * @apiNote Used internally
         * @return the next index, if
         */
        @Override
        public int nextIndex() {
            return index;
        }

        @Override
        public int previousIndex() {
            // Java documentation says just return -1 if prev is out of bounds
            return index - 1;
        }

        @Override
        public void remove() {
            if (direction == 0) {
                throw new IllegalStateException();
            }

            NodeInfo ni = n._removeItem(i - ((direction == 1) ? 1 : 0));
            this.n = ni.node;
            this.i = ni.offset;
            this.index = ni.calculateIndex();
            direction = 0;
        }

        @Override
        public void set(E e) {
            if (e == null) {
                throw new NullPointerException();
            }

            if (direction == 0 || (i == 0 && n.previous == head)) {
                throw new IllegalStateException();
            }

            if (direction == -1) {
                n.data[i] = e;
            } else {
                if (i == 0) {
                    n.previous.data[n.previous.count - 1] = e;
                } else {
                    n.data[i - 1] = e;
                }
            }
        }

        @Override
        public void add(E e) {
            NodeInfo newpos = n._addItem(i, e);
            n = newpos.node;
            i = newpos.offset;
            this.index = newpos.calculateIndex();
            this.next();
            direction = 0;
        }
    }

    private class StoutIterator implements Iterator<E> {
        private Node n;
        private int i;
        private int index;

        public StoutIterator() {
            n = head.next;
            i = 0;
            index = 0;
        }

        public StoutIterator(int pos) {
            if (pos >= size) {
                throw new IndexOutOfBoundsException();
            }

            NodeInfo no = findNodeByLogicalIndex(pos);
            n = no.node;
            i = no.offset;
            index = no.calculateIndex();
        }

        @Override
        public boolean hasNext() {
            return index < size && n != tail;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            E val = n.data[i];

            i++;
            index++;

            if (i == n.count) {
                i = 0;
                n = n.next;
            }

            return val;
        }
    }

    private class NDComp implements Comparator<E> {

        @Override
        public int compare(E o1, E o2) {
            return o1.compareTo(o2);
        }
    }
}