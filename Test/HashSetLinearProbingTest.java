import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HashSetLinearProbingTest {

    @Test
    void contains() {
        HashSetLinearProbing set = new HashSetLinearProbing(10);

        // Test empty set
        assertFalse(set.contains("Harry"));

        // Add elements and test contains
        set.add("Harry");
        set.add("Larry");
        set.add("Sue");

        assertTrue(set.contains("Harry"));
        assertTrue(set.contains("Larry"));
        assertTrue(set.contains("Sue"));
        assertFalse(set.contains("Bob"));
    }

    @Test
    void add() {
        HashSetLinearProbing set = new HashSetLinearProbing(10);

        // Test adding new elements
        assertTrue(set.add("Harry"));
        assertEquals(1, set.size());

        assertTrue(set.add("Larry"));
        assertEquals(2, set.size());

        // Test adding duplicate
        assertFalse(set.add("Harry"));
        assertEquals(2, set.size()); // Size should not change

        // Test adding more elements
        assertTrue(set.add("Sue"));
        assertTrue(set.add("Bob"));
        assertEquals(4, set.size());
    }

    @Test
    void remove() {
        HashSetLinearProbing set = new HashSetLinearProbing(10);

        // Add elements
        set.add("Harry");
        set.add("Larry");
        set.add("Sue");

        // Test removing existing element
        assertTrue(set.remove("Larry"));
        assertEquals(2, set.size());
        assertFalse(set.contains("Larry"));

        // Test removing non-existent element
        assertFalse(set.remove("Bob"));
        assertEquals(2, set.size());

        // Test removing already removed element
        assertFalse(set.remove("Larry"));
        assertEquals(2, set.size());

        // Verify other elements still exist
        assertTrue(set.contains("Harry"));
        assertTrue(set.contains("Sue"));
    }

    @Test
    void size() {
        HashSetLinearProbing set = new HashSetLinearProbing(10);

        assertEquals(0, set.size());

        set.add("Harry");
        assertEquals(1, set.size());

        set.add("Larry");
        set.add("Sue");
        assertEquals(3, set.size());

        set.remove("Larry");
        assertEquals(2, set.size());

        set.remove("Harry");
        set.remove("Sue");
        assertEquals(0, set.size());
    }

    @Test
    void testCollisionHandling() {
        // Test with small table to force collisions
        HashSetLinearProbing set = new HashSetLinearProbing(5);

        set.add("A");
        set.add("B");
        set.add("C");
        set.add("D");

        assertTrue(set.contains("A"));
        assertTrue(set.contains("B"));
        assertTrue(set.contains("C"));
        assertTrue(set.contains("D"));
        assertEquals(4, set.size());
    }

    @Test
    void testRemoveAndReAdd() {
        HashSetLinearProbing set = new HashSetLinearProbing(10);

        // Add, remove, and re-add same element
        set.add("Harry");
        assertTrue(set.contains("Harry"));

        set.remove("Harry");
        assertFalse(set.contains("Harry"));

        set.add("Harry");
        assertTrue(set.contains("Harry"));
        assertEquals(1, set.size());
    }

    @Test
    void testMultipleOperations() {
        HashSetLinearProbing set = new HashSetLinearProbing(10);

        // Complex sequence of operations
        set.add("Harry");
        set.add("Larry");
        set.add("Sue");
        set.add("Bob");
        set.add("Martin");

        assertEquals(5, set.size());

        set.remove("Larry");
        set.remove("Bob");

        assertEquals(3, set.size());

        // Add new element in deleted slot
        set.add("Simon");

        assertEquals(4, set.size());
        assertTrue(set.contains("Harry"));
        assertTrue(set.contains("Sue"));
        assertTrue(set.contains("Martin"));
        assertTrue(set.contains("Simon"));
        assertFalse(set.contains("Larry"));
        assertFalse(set.contains("Bob"));
    }
}