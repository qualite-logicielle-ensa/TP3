package com.library.service;

import com.library.model.Book;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book testBook;

    @BeforeEach
    void setUp() {
        testBook = new Book("Test Book", "Test Author", "Fiction");
        testBook.setId(1L);
    }

    @Test
    void testGetAllBooks() {
        List<Book> books = Arrays.asList(testBook, new Book("Book 2", "Author 2", "Non-Fiction"));
        when(bookRepository.findAll()).thenReturn(books);

        List<Book> result = bookService.getAllBooks();

        assertEquals(2, result.size());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void testGetBookById() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));

        Optional<Book> result = bookService.getBookById(1L);

        assertTrue(result.isPresent());
        assertEquals("Test Book", result.get().getTitle());
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void testGetBookByIdNotFound() {
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Book> result = bookService.getBookById(999L);

        assertFalse(result.isPresent());
        verify(bookRepository, times(1)).findById(999L);
    }

    @Test
    void testSaveBook() {
        when(bookRepository.save(any(Book.class))).thenReturn(testBook);

        Book result = bookService.saveBook(testBook);

        assertNotNull(result);
        assertEquals("Test Book", result.getTitle());
        verify(bookRepository, times(1)).save(testBook);
    }

    @Test
    void testDeleteBook() {
        doNothing().when(bookRepository).deleteById(1L);

        bookService.deleteBook(1L);

        verify(bookRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetBooksByAuthor() {
        List<Book> books = Arrays.asList(testBook);
        when(bookRepository.findByAuthor("Test Author")).thenReturn(books);

        List<Book> result = bookService.getBooksByAuthor("Test Author");

        assertEquals(1, result.size());
        assertEquals("Test Author", result.get(0).getAuthor());
        verify(bookRepository, times(1)).findByAuthor("Test Author");
    }

    @Test
    void testGetBooksByGenre() {
        List<Book> books = Arrays.asList(testBook);
        when(bookRepository.findByGenre("Fiction")).thenReturn(books);

        List<Book> result = bookService.getBooksByGenre("Fiction");

        assertEquals(1, result.size());
        assertEquals("Fiction", result.get(0).getGenre());
        verify(bookRepository, times(1)).findByGenre("Fiction");
    }
}

