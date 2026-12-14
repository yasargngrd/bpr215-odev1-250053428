import java.util.NoSuchElementException;

public class CircularArrayQueue<T> implements SimpleQueue<T> {

    private Object[] elements;
    private int head;
    private int tail;
    private int size;

    public CircularArrayQueue() {
        elements = new Object[4];
        head = 0;
        tail = 0;
        size = 0;
    }

    public void enqueue(T item) {
        if (size == elements.length) {
            grow();
        }

        elements[tail] = item;
        tail = (tail + 1) % elements.length;
        size++;
    }

    private void grow() {
        Object[] newElements = new Object[elements.length * 2];

        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(head + i) % elements.length];
        }

        elements = newElements;
        head = 0;
        tail = size;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Kuyruk boş.");
        }

        T item = (T) elements[head];
        elements[head] = null;

        head = (head + 1) % elements.length;
        size--;

        return item;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Kuyruk boş.");
        }

        return (T) elements[head];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return elements.length;
    }

    public String toString() {
        String result = "[";

        for (int i = 0; i < size; i++) {
            result += elements[(head + i) % elements.length];

            if (i < size - 1) {
                result += ", ";
            }
        }

        return result + "]";
    }
}