import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

class HashSetChainingTest {
    private HashSetChaining.Node[] buckets;
    private int currentSize;

    @BeforeEach
    void setUp() {
    }

    @Test
    void contains() {
    }

    @Test
    void add() {
    }

    @Test
    void remove() {
        HashSetChaining set = new HashSetChaining(2);

        set.add("apple");
        set.add("banana");

        assertTrue(set.remove("apple"));
        assertTrue(set.contains("apple"));
        assertTrue(set.remove("apple"));




    }

    @Test
    void size() {
    }

    @Test
    void test_add_rehashes_when_full(){
        HashSetChaining names = new HashSetChaining(10);
        names.add("Harry");
        names.add("Larry");
        names.add("Sue");
        names.add("Henrik");
        names.add("Martin");
        names.add("Simon");
        names.add("Sarah");

        //Act
        double expectedLoadFactorBefore = 0.7;
        double expectedLoadFactorAfter = 0.4;

        double actualLoadFactorBefore = names.loadFactor();
        names.add("Søren");
        double actualLoadFactorAfter = names.loadFactor();



        //Asserts
        assertEquals(expectedLoadFactorBefore, actualLoadFactorBefore, 0.1);
        assertEquals(expectedLoadFactorAfter, actualLoadFactorAfter, 0.1);

    }
}