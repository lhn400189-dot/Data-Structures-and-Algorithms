import java.util.EmptyStackException;

public class ArrayStack<T> {
    // Array to store stack elements
    private T[] array;
    // Number of elements in the stack
    private int size;
    // Initial capacity of the stack
    private int capacity;

    // Constructor to initialize the stack
    public ArrayStack() {
        // Set initial capacity to 20
        capacity = 20;
        // Initialize array with a size of 10
        array = (T[]) new Object[10];
        // Initialize the size of the stack to 0
        size = 0;
    }

    // Get the number of elements in the stack
    public int size() {
        return size;
    }

    //Check if the stack is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Expand the array when it is full
    private void expand() {
        // Create a new array with double the size
        T[] newArray = (T[]) new Object[array.length * 2];
        // Copy elements from the old array to the new array
        System.arraycopy(array, 0, newArray, 0, array.length);
        // Replace the old array with the new array
        array = newArray;
    }

    // Push an element onto the stack
    public void push(T item) {
        // If the stack is full, expand the array
        if (size == capacity) {
            expand();
        }
        // Add the new element to the stack and increase the size
        array[size++] = item;
    }

    // Pop an element from the stack
    public T pop() {
        // If the stack is empty, throw an exception
        if (isEmpty()){
            throw new EmptyStackException();
        }
        // Return the top element and decrease the size
        return array[--size];
    }

    // Peek at the top element of the stack without removing it
    public T peek() {
        // If the stack is empty, throw an exception
        if (isEmpty()){
            throw new EmptyStackException();
        }
        // Return the top element
        return array[size - 1];
    }
}
