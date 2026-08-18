package no.loopacademy.manager;

import no.loopacademy.Data.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class BookManager {

    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public void updateBook(String originalTitle, Book updatedBook) {
        Book book = findBook(originalTitle);
        if (book != null) {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
        }
    }

    public Book findBook(String title) {
        for (Book book : books) {
            if (Objects.equals(book.getTitle(), title)) return book;
        }
        return null;
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }
}
