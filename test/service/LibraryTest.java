package service;

import model.Book;
import model.Member;
import model.Loan;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {

    private Library library;
    private Book book;
    private Member member;

    @BeforeEach
    void setUp() {

        library = new Library();

        book = new Book(
                1, "Java Fundamentals",
                2024, "Alex", "ISBN123"
        );

        member = new Member(
                1, "John", "john@mail.com"
        );

        library.addItem(book);
        library.registerMember(member);
    }

    @Test
    void shouldBorrowAvailableBook() {

        boolean result = library.borrowItem(1, 1);

        assertTrue(result);
        assertFalse(book.isAvailable());
        assertEquals(1, library.getActiveLoans().size());

        Loan loan = library.getActiveLoans().get(0);

        assertSame(book, loan.getItem());
        assertSame(member, loan.getMember());
        assertTrue(loan.isActive());
    }

    @Test
    void shouldRejectBorrowingUnavailableBook() {
        boolean borrow1 = library.borrowItem(1, 1);
        boolean borrow2 = library.borrowItem(1, 1);

        assertTrue(borrow1);
        assertFalse(borrow2);

        assertEquals(1, library.getActiveLoans().size());
    }

    @Test
    void shouldRejectBorrowingWithUnknownMember() {
        boolean result = library.borrowItem(2, 1);

        assertFalse(result);
        assertTrue(book.isAvailable());
        assertEquals(0, library.getActiveLoans().size());
    }

    @Test
    void shouldRejectBorrowingUnknownBook() {
        boolean result = library.borrowItem(1, 2);

        assertFalse(result);
        assertEquals(0, library.getActiveLoans().size());
    }

    @Test
    void shouldReturnBorrowedBook() {

        assertTrue(library.borrowItem(1, 1));

        Loan loan = library.getActiveLoans().get(0);

        boolean result = library.returnItem(loan.getId());

        assertTrue(result);
        assertTrue(book.isAvailable());
        assertFalse(loan.isActive());
        assertNotNull(loan.getReturnDate());
        assertEquals(0, library.getActiveLoans().size());
    }

    @Test
    void shouldRejectReturnAlreadyReturnedBook() {

        assertTrue(library.borrowItem(1, 1));

        Loan loan = library.getActiveLoans().get(0);

        boolean firstReturn = library.returnItem(loan.getId());
        boolean secondReturn = library.returnItem(loan.getId());

        assertTrue(firstReturn);
        assertFalse(secondReturn);

        assertTrue(book.isAvailable());
        assertFalse(loan.isActive());
    }

    @Test
    void shouldPreventRemovingBorrowedBook() {
        library.borrowItem(1, 1);

        boolean removed = library.removeItem(book.getId());
        assertFalse(removed);
        assertEquals(1, library.getItems().size());
    }

    @Test
    void shouldPreventRemovingMemberWithActiveLoan() {
        library.borrowItem(1, 1);

        boolean removed = library.removeMember(member.getId());
        assertFalse(removed);
        assertEquals(1, library.getMembers().size());
    }

    @Test
    void shouldPreserveLoanHistoryAfterReturn() {

        assertTrue(library.borrowItem(1, 1));

        Loan loan = library.getActiveLoans().get(0);

        assertTrue(library.returnItem(loan.getId()));

        assertEquals(0, library.getActiveLoans().size());
        assertEquals(1, library.getAllLoans().size());
        assertSame(loan, library.getAllLoans().get(0));
    }
}