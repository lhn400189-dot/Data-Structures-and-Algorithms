// Define a generic Entry class with key and value generics
public class Entry<K,V> {
    K key;
    V value;

    // Constructor that initializes an entry with a key and a value
    public Entry(K key, V value) {
        this.key = key;
        this.value = value;
    }

    // Getter method for key
    public K getKey() {
        return key;
    }

    // Setter method for key
    public void setKey(K key) {
        this.key = key;
    }

    // Getter method for value
    public V getValue() {
        return value;
    }

    // Setter method for value
    public void setValue(V value) {
        this.value = value;
    }

    // Override the toString method to return a string representation of the entry
    @Override
    public String toString() {
        return "Entry{" +
                "key=" + key +
                ", value=" + value +
                '}';
    }
}
