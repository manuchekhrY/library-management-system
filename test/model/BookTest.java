package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    private Book book;

    @BeforeEach
    void setUp() {
        book = new Book(
                1, "Java Fundamentals",
                2024, "Alex", "ISBN123"
        );
    }

    @Test
    void shouldBeAvailableInitially() {
        assertTrue(book.isAvailable());
    }

    @Test
    void shouldBecomeUnavailableAfterBorrowing() {
        book.borrow();

        assertFalse(book.isAvailable());
    }

    @Test
    void shouldBecomeAvailableAfterReturning() {
        book.borrow();
        book.returnItem();

        assertTrue(book.isAvailable());
    }

    @Test
    void shouldUpdateTitle() {
        book.setTitle("Advanced Java Fundamentals");
        assertEquals("Advanced Java Fundamentals", book.getTitle());
    }

    @Test
    void shouldRejectInvalidTitle() {
        assertThrows(IllegalArgumentException.class, () -> book.setTitle(""));
    }

    @Test
    void shouldPreserveTitleAfterFailedUpdate() {
        assertThrows(IllegalArgumentException.class, () -> book.setTitle(null));

        assertEquals("Java Fundamentals", book.getTitle());
    }

    @Test
    void shouldPreserveDetailsAfterInvalidUpdate() {
        assertThrows(IllegalArgumentException.class, () -> book.updateDetails("New Title", 0));
        assertEquals("Java Fundamentals", book.getTitle());
        assertEquals(2024, book.getPublicationYear());

    }
}