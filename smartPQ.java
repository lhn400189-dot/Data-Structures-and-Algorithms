import java.util.NoSuchElementException;

// Define a generic priority queue class with key and value generics
public class smartPQ <K extends Comparable<K>, V> {
    private Entry<K, V>[] heap;
    private int size;
    private boolean isMinHeap;

    // Constructor initializes the priority queue as an empty min-heap
    public smartPQ() {
        heap = new Entry[10];
        size = 0;
        isMinHeap = true;
    }

    // Method to resize the heap array when capacity is reached
    private void resize() {
        Entry<K,V>[] newHeap = new Entry[heap.length * 2];
        for (int i = 0; i < heap.length; i++) {
            newHeap[i] = heap[i];
        }
        heap = newHeap;
    }

    // Calculate the index of the parent of a given index
    private int parent(int index) {
        return (index - 1) / 2;
    }

    // Calculate the index of the left child of a given index
    private int leftChild(int index) {
        return 2 * index + 1;
    }

    // Calculate the index of the right child of a given index
    private int rightChild(int index) {
        return 2 *index + 2;
    }

    // Swap two elements in the heap array
    private void swap(int i, int j) {
        Entry<K, V> temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    // Compare two entries based on the heap type
    private boolean compare(Entry<K,V> a,Entry<K,V> b ) {
        if (isMinHeap) {
            return a.getKey().compareTo(b.getKey()) < 0;
        }else {
            return a.getKey().compareTo(b.getKey()) > 0;
        }
    }

    // Method to "heapify up" from the given index
    public void upHeap(int index) {
        while (index > 0 && compare(heap[index], heap[parent(index)])) {
            swap(index,parent(index));
            index = parent(index);
        }
    }

    // Method to "heapify down" from the given index
    public void downHeap(int index) {
        int smallest = index;
        int left = leftChild(index);
        int right = rightChild(index);

        if (left < size && compare(heap[left], heap[smallest])) {
            smallest = left;
        }
        if (right < size && compare(heap[right], heap[smallest])) {
            smallest = right;
        }
        if (smallest != index) {
            swap(index, smallest);
            downHeap(smallest);
        }
    }

    // Method to insert a new entry with a key and value into the heap
    public Entry<K, V> insert (K key,V value) {
        if (size == heap.length) {
            resize();
        }
        Entry<K, V> newEntry = new Entry<>(key,value);
        heap[size] = newEntry;
        size++;
        upHeap(size - 1);
        return newEntry;
    }

    // Remove and return the top element of the heap
    public Entry<K,V> removeTop() {
        if (size == 0) {
            throw new NoSuchElementException();
        }
        Entry<K,V> top = heap[0];
        heap[0] = heap[size - 1];
        size--;
        downHeap(0);
        return top;
    }

    // Return the top element of the heap without removing it
    public Entry<K,V> top() {
        if (size == 0) {
            throw new NoSuchElementException();
        }
        return heap[0];
    }

    // Remove a specific entry from the heap
    public void remove(Entry<K,V> entry) {
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (heap[i].equals(entry)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            throw new NoSuchElementException();
        }
        heap[index] = heap[size - 1];
        size--;
        if (index < size) {
            upHeap(index);
            downHeap(index);
        }
    }

    // Replace the key of an entry and return the old key
    public K replaceKey(Entry<K,V> entry, K newKey) {
        K oldKey = entry.getKey();
        entry.setKey(newKey);
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (heap[i].equals(entry)) {
                index = i;
                break;
            }
        }
        upHeap(index);
        downHeap(index);
        return oldKey;
    }

    // Replace the value of an entry and return the old value
    public V replaceValue(Entry<K,V> entry, V newValue) {
        V oldValue = entry.getValue();
        entry.setValue(newValue);
        return oldValue;
    }

    // Toggle the heap type between min-heap and max-heap
    public void toggle() {
        isMinHeap = !isMinHeap;
        for (int i = size/2 - 1; i >= 0; i--) {
            downHeap(i);
        }
    }

    // Return the current state of the heap as a string
    public String state() {
        if (isMinHeap) {
            return "Min-Heap";
        } else {
            return "Max-Heap";
        }
    }

    // Check if the heap is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Return the current size of the heap
    public int size() {
        return size;
    }

}
