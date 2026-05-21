package com.csci235.intent;

import java.util.ArrayList;
import java.util.List;

public class Book {
    public final String title;
    public final String bookAuthor;
    public final String blurber;

    public Book(String title, String bookAuthor, String blurber) {
        this.title = title;
        this.bookAuthor = bookAuthor;
        this.blurber = blurber;
    }

    public static List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();

        books.add(new Book("The Midnight Library", "Matt Haig", "Stephen King"));
        books.add(new Book("Project Hail Mary", "Andy Weir", "Stephen King"));
        books.add(new Book("Klara and the Sun", "Kazuo Ishiguro", "Stephen King"));
        books.add(new Book("The Vanishing Half", "Brit Bennett", "Jodi Picoult"));
        books.add(new Book("The Invisible Life of Addie LaRue", "V.E. Schwab", "Jodi Picoult"));
        books.add(new Book("A Little Life", "Hanya Yanagihara", "Colson Whitehead"));
        books.add(new Book("Lincoln in the Bardo", "George Saunders", "Colson Whitehead"));
        books.add(new Book("Normal People", "Sally Rooney", "Ann Patchett"));
        books.add(new Book("Educated", "Tara Westover", "Ann Patchett"));
        books.add(new Book("Where the Crawdads Sing", "Delia Owens", "Reese Witherspoon"));
        books.add(new Book("The Four Winds", "Kristin Hannah", "Reese Witherspoon"));
        books.add(new Book("Demon Copperhead", "Barbara Kingsolver", "Ann Patchett"));
        books.add(new Book("Tomorrow, and Tomorrow, and Tomorrow", "Gabrielle Zevin", "Stephen King"));
        books.add(new Book("The Women", "Kristin Hannah", "Jodi Picoult"));
        books.add(new Book("James", "Percival Everett", "Colson Whitehead"));

        return books;
    }

    public static List<Book> getBooksByBlurber(String blurberName) {
        List<Book> result = new ArrayList<>();
        for (Book book : getAllBooks()) {
            if (book.blurber.equalsIgnoreCase(blurberName.trim())) {
                result.add(book);
            }
        }
        return result;
    }
}
