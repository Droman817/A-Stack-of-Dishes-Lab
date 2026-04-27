package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DishStackTest {

    @Test
    void testPushAndSize() {
        DishStack stack = new DishStack();

        stack.push(new Dish("One"));
        stack.push(new Dish("Two"));

        assertEquals(2, stack.size());
    }

    @Test
    void testPeek() {
        DishStack stack = new DishStack();

        stack.push(new Dish("One"));
        stack.push(new Dish("Two"));

        assertEquals("Two", stack.peek().description);
    }

    @Test
    void testPop() {
        DishStack stack = new DishStack();

        stack.push(new Dish("One"));
        stack.push(new Dish("Two"));

        Dish popped = stack.pop();

        assertEquals("Two", popped.description);
        assertEquals(1, stack.size());
    }

    @Test
    void testEmptyPop() {
        DishStack stack = new DishStack();

        assertNull(stack.pop());
    }
}