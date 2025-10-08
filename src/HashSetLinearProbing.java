/**
 * This class implements a hash set using separate chaining.
 */
public class HashSetLinearProbing {
    private Object[] buckets;
    private int currentSize;
    private static final String DELETED = "DELETED";

    /**
     * Constructs a hash table.
     *
     * @param bucketsLength the length of the buckets array
     */
    public HashSetLinearProbing(int bucketsLength) {
        buckets = new Object[bucketsLength];
        currentSize = 0;
    }

    /**
     * Tests for set membership.
     *
     * @param x an object
     * @return true if x is an element of this set
     */
    public boolean contains(Object x) {
        int h = hashValue(x);
        int i = h;

        // Linear probing: check until we find the element, null, or loop back
        do {
            if (buckets[i] == null) {
                return false; // Empty slot, element not found
            }
            if (buckets[i] != DELETED && buckets[i].equals(x)) {
                return true; // Found the element
            }
            i = (i + 1) % buckets.length; // Move to next slot
        } while (i != h); // Stop if we've looped back to start

        return false; // Not found after checking all slots
    }

    /**
     * Adds an element to this set.
     *
     * @param x an object
     * @return true if x is a new object, false if x was already in the set
     */
    public boolean add(Object x) {
        int h = hashValue(x);
        int i = h;

        // Linear probing: find first empty or deleted slot, or check if element exists
        do {
            if (buckets[i] == null || buckets[i] == DELETED) {
                // Found empty or deleted slot, insert here
                buckets[i] = x;
                currentSize++;
                return true;
            }
            if (buckets[i].equals(x)) {
                // Element already exists
                return false;
            }
            i = (i + 1) % buckets.length; // Move to next slot
        } while (i != h); // Stop if we've looped back to start

        // Table is full
        return false;
    }

    /**
     * Removes an object from this set.
     *
     * @param x an object
     * @return true if x was removed from this set, false if x was not an
     * element of this set
     */
    public boolean remove(Object x) {
        int h = hashValue(x);
        int i = h;

        // Linear probing: find the element
        do {
            if (buckets[i] == null) {
                return false; // Empty slot, element not found
            }
            if (buckets[i] != DELETED && buckets[i].equals(x)) {
                // Found the element, mark as deleted
                buckets[i] = DELETED;
                currentSize--;
                return true;
            }
            i = (i + 1) % buckets.length; // Move to next slot
        } while (i != h); // Stop if we've looped back to start

        return false; // Not found
    }

    /**
     * Gets the number of elements in this set.
     *
     * @return the number of elements
     */
    public int size() {
        return currentSize;
    }

    private int hashValue(Object x) {
        int h = x.hashCode();
        if (h < 0) {
            h = -h;
        }
        h = h % buckets.length;
        return h;
    }

    /**
     * Calculates the load factor of the hash table.
     *
     * @return the load factor (currentSize / buckets.length)
     */
    public double loadFactor() {
        return ((double) currentSize / buckets.length);
    }

}

