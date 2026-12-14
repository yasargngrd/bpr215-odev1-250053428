import java.util.NoSuchElementException;

public class LinkedStack<T> implements SimpleStack<T> {

    private Node<T> top;
    private int size;

    public void push(T item) {
        Node<T> newNode = new Node<>(item);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Yığın boş.");
        }

        T value = top.value;
        top = top.next;
        size--;

        return value;
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Yığın boş.");
        }

        return top.value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        top = null;
        size = 0;
    }

    public String toString() {
        String result = "[";
        Node<T> current = top;

        while (current != null) {
            result += current.value;

            if (current.next != null) {
                result += ", ";
            }

            current = current.next;
        }

        return result + "]";
    }
}