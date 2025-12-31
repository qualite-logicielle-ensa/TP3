package com.library.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void testDefaultConstructor() {
        Book book = new Book();
        assertNotNull(book);
        assertNull(book.getId());
        assertNull(book.getTitle());
        assertNull(book.getAuthor());
        assertNull(book.getGenre());
    }

    @Test
    void testParameterizedConstructor() {
        Book book = new Book("Clean Code", "Robert C. Martin", "Programming");

        assertNotNull(book);
        assertNull(book.getId()); // ID is null before persistence
        assertEquals("Clean Code", book.getTitle());
        assertEquals("Robert C. Martin", book.getAuthor());
        assertEquals("Programming", book.getGenre());
    }

    @Test
    void testSettersAndGetters() {
        Book book = new Book();

        book.setId(1L);
        book.setTitle("Design Patterns");
        book.setAuthor("Gang of Four");
        book.setGenre("Software Engineering");

        assertEquals(1L, book.getId());
        assertEquals("Design Patterns", book.getTitle());
        assertEquals("Gang of Four", book.getAuthor());
        assertEquals("Software Engineering", book.getGenre());
    }

    @Test
    void testTitleSetter() {
        Book book = new Book();
        book.setTitle("The Pragmatic Programmer");
        assertEquals("The Pragmatic Programmer", book.getTitle());
    }

    @Test
    void testAuthorSetter() {
        Book book = new Book();
        book.setAuthor("Andrew Hunt");
        assertEquals("Andrew Hunt", book.getAuthor());
    }

    @Test
    void testGenreSetter() {
        Book book = new Book();
        book.setGenre("Technology");
        assertEquals("Technology", book.getGenre());
    }

    @Test
    void testIdSetter() {
        Book book = new Book();
        book.setId(100L);
        assertEquals(100L, book.getId());
    }

    @Test
    void testToString() {
        Book book = new Book("Test Book", "Test Author", "Test Genre");
        book.setId(1L);

        String expectedString = "Book{id=1, title='Test Book', author='Test Author', genre='Test Genre'}";
        assertEquals(expectedString, book.toString());
    }

    @Test
    void testToStringWithNullId() {
        Book book = new Book("Test Book", "Test Author", "Test Genre");

        String result = book.toString();
        assertTrue(result.contains("Test Book"));
        assertTrue(result.contains("Test Author"));
        assertTrue(result.contains("Test Genre"));
    }

    @Test
    void testToStringWithNullGenre() {
        Book book = new Book("Test Book", "Test Author", null);
        book.setId(1L);

        String expectedString = "Book{id=1, title='Test Book', author='Test Author', genre='null'}";
        assertEquals(expectedString, book.toString());
    }

    @Test
    void testBookWithOnlyRequiredFields() {
        Book book = new Book("Essential Book", "Unknown Author", null);

        assertEquals("Essential Book", book.getTitle());
        assertEquals("Unknown Author", book.getAuthor());
        assertNull(book.getGenre());
    }
}
