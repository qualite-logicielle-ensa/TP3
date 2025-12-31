package com.library.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class LoanTest {

    private Book testBook;
    private Member testMember;

    @BeforeEach
    void setUp() {
        testBook = new Book("Test Book", "Test Author", "Fiction");
        testBook.setId(1L);

        testMember = new Member("Test Member", "123 Test St", "555-0000");
        testMember.setId(1L);
    }

    @Test
    void testDefaultConstructor() {
        Loan loan = new Loan();
        assertNotNull(loan);
        assertNull(loan.getId());
        assertNull(loan.getLoanDate());
        assertNull(loan.getReturnDate());
        assertNull(loan.getBook());
        assertNull(loan.getMember());
    }

    @Test
    void testParameterizedConstructor() {
        LocalDate loanDate = LocalDate.of(2025, 12, 1);
        Loan loan = new Loan(loanDate, testBook, testMember);

        assertNotNull(loan);
        assertNull(loan.getId()); // ID is null before persistence
        assertEquals(loanDate, loan.getLoanDate());
        assertNull(loan.getReturnDate());
        assertEquals(testBook, loan.getBook());
        assertEquals(testMember, loan.getMember());
    }

    @Test
    void testSettersAndGetters() {
        Loan loan = new Loan();
        LocalDate loanDate = LocalDate.of(2025, 12, 1);
        LocalDate returnDate = LocalDate.of(2025, 12, 15);

        loan.setId(1L);
        loan.setLoanDate(loanDate);
        loan.setReturnDate(returnDate);
        loan.setBook(testBook);
        loan.setMember(testMember);

        assertEquals(1L, loan.getId());
        assertEquals(loanDate, loan.getLoanDate());
        assertEquals(returnDate, loan.getReturnDate());
        assertEquals(testBook, loan.getBook());
        assertEquals(testMember, loan.getMember());
    }

    @Test
    void testLoanDateSetter() {
        Loan loan = new Loan();
        LocalDate loanDate = LocalDate.of(2025, 11, 1);
        loan.setLoanDate(loanDate);
        assertEquals(loanDate, loan.getLoanDate());
    }

    @Test
    void testReturnDateSetter() {
        Loan loan = new Loan();
        LocalDate returnDate = LocalDate.of(2025, 12, 1);
        loan.setReturnDate(returnDate);
        assertEquals(returnDate, loan.getReturnDate());
    }

    @Test
    void testBookSetter() {
        Loan loan = new Loan();
        loan.setBook(testBook);
        assertEquals(testBook, loan.getBook());
    }

    @Test
    void testMemberSetter() {
        Loan loan = new Loan();
        loan.setMember(testMember);
        assertEquals(testMember, loan.getMember());
    }

    @Test
    void testIdSetter() {
        Loan loan = new Loan();
        loan.setId(99L);
        assertEquals(99L, loan.getId());
    }

    @Test
    void testToString() {
        LocalDate loanDate = LocalDate.of(2025, 12, 1);
        LocalDate returnDate = LocalDate.of(2025, 12, 15);
        Loan loan = new Loan(loanDate, testBook, testMember);
        loan.setId(1L);
        loan.setReturnDate(returnDate);

        String result = loan.toString();
        assertTrue(result.contains("id=1"));
        assertTrue(result.contains("loanDate=2025-12-01"));
        assertTrue(result.contains("returnDate=2025-12-15"));
        assertTrue(result.contains("book="));
        assertTrue(result.contains("member="));
    }

    @Test
    void testToStringWithNullReturnDate() {
        LocalDate loanDate = LocalDate.of(2025, 12, 1);
        Loan loan = new Loan(loanDate, testBook, testMember);
        loan.setId(2L);

        String result = loan.toString();
        assertTrue(result.contains("id=2"));
        assertTrue(result.contains("loanDate=2025-12-01"));
        assertTrue(result.contains("returnDate=null"));
    }

    @Test
    void testLoanWithoutReturnDate() {
        LocalDate loanDate = LocalDate.now();
        Loan loan = new Loan(loanDate, testBook, testMember);

        assertEquals(loanDate, loan.getLoanDate());
        assertNull(loan.getReturnDate());
        assertEquals(testBook, loan.getBook());
        assertEquals(testMember, loan.getMember());
    }

    @Test
    void testActiveLoan() {
        LocalDate loanDate = LocalDate.now();
        Loan loan = new Loan(loanDate, testBook, testMember);

        assertNotNull(loan.getLoanDate());
        assertNull(loan.getReturnDate()); // Active loan has no return date
    }

    @Test
    void testReturnedLoan() {
        LocalDate loanDate = LocalDate.of(2025, 11, 1);
        LocalDate returnDate = LocalDate.of(2025, 11, 15);
        Loan loan = new Loan(loanDate, testBook, testMember);
        loan.setReturnDate(returnDate);

        assertNotNull(loan.getReturnDate()); // Returned loan has a return date
        assertTrue(loan.getReturnDate().isAfter(loan.getLoanDate()));
    }
}
