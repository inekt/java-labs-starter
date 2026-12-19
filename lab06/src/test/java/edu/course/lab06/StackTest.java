
package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    @Test
    void stackIsEmptyAtStart() {
        Stack<String> stack = new Stack<>();

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void pushesAndPopsElements() {
        Stack<String> stack = new Stack<>();

        stack.push("First");
        stack.push("Second");

        assertEquals("Second", stack.pop());
        assertEquals("First", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void peekDoesNotRemoveElement() {
        Stack<Integer> stack = new Stack<>();

        stack.push(10);

        assertEquals(10, stack.peek());
        assertEquals(1, stack.size());
    }

    @Test
    void throwsExceptionWhenPoppingEmptyStack() {
        Stack<String> stack = new Stack<>();

        assertThrows(NoSuchElementException.class, stack::pop);
    }

    @Test
    void throwsExceptionWhenPeekingEmptyStack() {
        Stack<String> stack = new Stack<>();

        assertThrows(NoSuchElementException.class, stack::peek);
    }

    @Test
    void doesNotAcceptNull() {
        Stack<String> stack = new Stack<>();

        assertThrows(
                IllegalArgumentException.class,
                () -> stack.push(null)
        );
    }
}
