
package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void equalBooksShouldFindValueInHashMap() {
        Book book1 = new Book("12345", "Java Basics");
        Book book2 = new Book("12345", "Java Advanced");

        Map<Book, String> library = new HashMap<>();
        library.put(book1, "Available");

        assertEquals("Available", library.get(book2));
    }

    @Test
    void booksWithDifferentIsbnShouldNotBeEqual() {
        Book book1 = new Book("12345", "Java Basics");
        Book book2 = new Book("67890", "Java Basics");

        assertNotEquals(book1, book2);
    }

    @Test
    void equalBooksShouldHaveSameHashCode() {
        Book book1 = new Book("12345", "Java Basics");
        Book book2 = new Book("12345", "Another title");

        assertEquals(book1.hashCode(), book2.hashCode());
    }
}
