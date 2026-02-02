import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;

public class MyArrayTest {

    @Test
    public void testAddAndGet() {
        MyArray<String> arr = new MyArray<>();
        assertTrue(arr.add("A"));
        assertTrue(arr.add("B"));
        assertEquals(2, arr.size());
        assertEquals("A", arr.get(0));
        assertEquals("B", arr.get(1));
    }

    @Test
    public void testAddAtIndex() {
        MyArray<String> arr = new MyArray<>();
        arr.add("A");
        arr.add("C");
        assertTrue(arr.add(1, "B")); // вставляем между A и C
        assertEquals("B", arr.get(1));
        assertEquals("C", arr.get(2));
    }

    @Test
    public void testRemoveByIndexAndObject() {
        MyArray<String> arr = new MyArray<>();
        arr.add("A");
        arr.add("B");
        arr.add("C");
        assertEquals("B", arr.remove(1));
        assertEquals(2, arr.size());
        assertTrue(arr.remove("A"));
        assertEquals(1, arr.size());
        assertFalse(arr.remove("X")); // нет такого элемента
    }

    @Test
    public void testContainsAndIndexOf() {
        MyArray<String> arr = new MyArray<>();
        arr.add("X");
        arr.add("Y");
        assertTrue(arr.contains("X"));
        assertEquals(0, arr.indexOf("X"));
        assertEquals(-1, arr.indexOf("Z"));
    }

    @Test
    public void testAddAll() {
        MyArray<String> arr1 = new MyArray<>();
        arr1.add("A");
        arr1.add("B");

        MyArray<String> arr2 = new MyArray<>();
        arr2.add("C");
        arr2.add("D");

        assertTrue(arr1.addAll(arr2));
        assertEquals(4, arr1.size());
        assertEquals("C", arr1.get(2));
        assertEquals("D", arr1.get(3));
    }

    @Test
    public void testAddAllAtIndex() {
        MyArray<String> arr1 = new MyArray<>();
        arr1.add("A");
        arr1.add("D");

        MyArray<String> arr2 = new MyArray<>();
        arr2.add("B");
        arr2.add("C");

        assertTrue(arr1.addAll(1, arr2)); // вставка в середину
        assertEquals("A", arr1.get(0));
        assertEquals("B", arr1.get(1));
        assertEquals("C", arr1.get(2));
        assertEquals("D", arr1.get(3));
    }

    @Test
    public void testRemoveAll() {
        MyArray<String> arr1 = new MyArray<>();
        arr1.add("A");
        arr1.add("B");
        arr1.add("C");
        arr1.add("B");

        MyArray<String> arr2 = new MyArray<>();
        arr2.add("B");
        arr2.add("D");

        assertTrue(arr1.removeAll(arr2)); // удаляет только одну "B"
        assertEquals(3, arr1.size());
        assertEquals("A", arr1.get(0));
        assertEquals("C", arr1.get(1));
        assertEquals("B", arr1.get(2)); // второй "B" остался
    }

    @Test
    public void testToArray() {
        MyArray<String> arr = new MyArray<>();
        arr.add("A");
        arr.add("B");
        Object[] array = arr.toArray();
        assertEquals(2, array.length);
        assertEquals("A", array[0]);
        assertEquals("B", array[1]);
    }
}
