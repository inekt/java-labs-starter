
package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IssueIdTest {

    @Test
    void equalIdsShouldHaveSameHashCode() {
        IssueId first = new IssueId("JAVA", 10);
        IssueId second = new IssueId("JAVA", 10);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentIdsShouldNotBeEqual() {
        IssueId first = new IssueId("JAVA", 10);
        IssueId second = new IssueId("JAVA", 11);

        assertNotEquals(first, second);
    }

    @Test
    void shouldReturnFalseWhenComparedWithNull() {
        IssueId id = new IssueId("JAVA", 10);

        assertFalse(id.equals(null));
    }

    @Test
    void shouldReturnFalseWhenComparedWithAnotherType() {
        IssueId id = new IssueId("JAVA", 10);

        assertFalse(id.equals("JAVA-10"));
    }

    @Test
    void shouldRejectInvalidNumber() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new IssueId("JAVA", 0)
        );
    }
}
