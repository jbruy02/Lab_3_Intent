package com.csci235.intent;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class BookTest {

    @Test
    public void getBooksByBlurber_returnsCorrectBooks() {
        List<Book> books = Book.getBooksByBlurber("Stephen King");
        assertFalse("Should find books blurbed by Stephen King", books.isEmpty());
        for (Book book : books) {
            assertEquals("Stephen King", book.blurber);
        }
    }

    @Test
    public void getBooksByBlurber_isCaseInsensitive() {
        List<Book> lower = Book.getBooksByBlurber("stephen king");
        List<Book> upper = Book.getBooksByBlurber("STEPHEN KING");
        List<Book> mixed = Book.getBooksByBlurber("Stephen King");
        assertEquals(lower.size(), mixed.size());
        assertEquals(upper.size(), mixed.size());
    }

    @Test
    public void getBooksByBlurber_returnsEmptyForUnknownAuthor() {
        List<Book> books = Book.getBooksByBlurber("Nobody Famous");
        assertTrue("Should return empty list for unknown blurber", books.isEmpty());
    }

    @Test
    public void getBooksByBlurber_trimsWhitespace() {
        List<Book> books = Book.getBooksByBlurber("  Stephen King  ");
        assertFalse("Should trim whitespace before matching", books.isEmpty());
    }

    @Test
    public void book_hasAllFields() {
        List<Book> books = Book.getAllBooks();
        for (Book book : books) {
            assertNotNull("title must not be null", book.title);
            assertNotNull("bookAuthor must not be null", book.bookAuthor);
            assertNotNull("blurber must not be null", book.blurber);
            assertFalse("title must not be empty", book.title.isEmpty());
            assertFalse("bookAuthor must not be empty", book.bookAuthor.isEmpty());
            assertFalse("blurber must not be empty", book.blurber.isEmpty());
        }
    }

    @Test
    public void getAllBooks_isNotEmpty() {
        List<Book> books = Book.getAllBooks();
        assertFalse("Book catalog should not be empty", books.isEmpty());
    }

    @Test
    public void getBooksByBlurber_eachBlurberHasUniqueResults() {
        List<Book> kingBooks = Book.getBooksByBlurber("Stephen King");
        List<Book> patchettBooks = Book.getBooksByBlurber("Ann Patchett");
        assertFalse(kingBooks.isEmpty());
        assertFalse(patchettBooks.isEmpty());
        // No book should appear in both lists (different blurbers)
        for (Book k : kingBooks) {
            for (Book p : patchettBooks) {
                assertFalse(
                    "Same book cannot be blurbed by two different people in our data",
                    k.title.equals(p.title)
                );
            }
        }
    }
}
