
package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class IssueRegistryTest {

    @Test
    void shouldFindTaskUsingEqualId() {
        IssueRegistry registry = new IssueRegistry();

        IssueId first = new IssueId("JAVA", 1);
        IssueId second = new IssueId("JAVA", 1);

        ProjectTask task = new ProjectTask(
                "Implement login",
                "Create login functionality"
        );

        registry.addOrUpdate(first, task);

        assertEquals(task, registry.get(second));
    }

    @Test
    void shouldReplaceTaskWithoutIncreasingSize() {
        IssueRegistry registry = new IssueRegistry();

        IssueId first = new IssueId("JAVA", 1);
        IssueId second = new IssueId("JAVA", 1);

        ProjectTask task1 = new ProjectTask(
                "First task", "Description 1"
        );

        ProjectTask task2 = new ProjectTask(
                "Updated task", "Description 2"
        );

        registry.addOrUpdate(first, task1);
        registry.addOrUpdate(second, task2);

        assertEquals(1, registry.size());
        assertEquals(task2, registry.get(first));
    }

    @Test
    void shouldKeepDifferentKeysWithSameHashCode() {
        Map<CollisionKey, String> map = new HashMap<>();

        CollisionKey first = new CollisionKey(1);
        CollisionKey second = new CollisionKey(2);

        map.put(first, "First");
        map.put(second, "Second");

        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, second);

        assertEquals("First", map.get(first));
        assertEquals("Second", map.get(second));

        assertEquals(2, map.size());
    }

    @Test
    void shouldRemoveTask() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("JAVA", 1);

        ProjectTask task = new ProjectTask(
                "Test", "Test description"
        );

        registry.addOrUpdate(id, task);

        ProjectTask removed = registry.remove(id);

        assertEquals(task, removed);
        assertFalse(registry.contains(id));
        assertEquals(0, registry.size());
    }

    @Test
    void shouldCheckIfTaskExists() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("JAVA", 1);

        assertFalse(registry.contains(id));

        registry.addOrUpdate(
                id,
                new ProjectTask("Test", "Description")
        );

        assertTrue(registry.contains(id));
    }

    @Test
    void shouldReturnNullForMissingTask() {
        IssueRegistry registry = new IssueRegistry();

        assertNull(registry.get(new IssueId("JAVA", 999)));
    }

    // Учебный ключ с намеренной коллизией
    private static class CollisionKey {

        private final int value;

        CollisionKey(int value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (!(obj instanceof CollisionKey)) {
                return false;
            }

            CollisionKey other = (CollisionKey) obj;
            return value == other.value;
        }

        @Override
        public int hashCode() {
            return 1;
        }

    }

    @Test
    void changingMutableKeyCanBreakHashMapLookup() {

        class MutableKey {
            int value;

            MutableKey(int value) {
                this.value = value;
            }

            @Override
            public boolean equals(Object obj) {
                if (!(obj instanceof MutableKey)) {
                    return false;
                }

                return value == ((MutableKey) obj).value;
            }

            @Override
            public int hashCode() {
                return Integer.hashCode(value);
            }
        }

        Map<MutableKey, String> map = new HashMap<>();

        MutableKey key = new MutableKey(10);

        map.put(key, "Hello");

        assertEquals("Hello", map.get(key));

        key.value = 20;

        assertNull(map.get(key));
    }

        
}
