package no.loopacademy.repository;

import no.loopacademy.Data.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class InMemoryBookRepository implements BookRepository {

    private final List<Book> books = new ArrayList<>();

    @Override
    public void add(Book book) {
        books.add(book);
    }

    @Override
    public void remove(Book book) {
        books.removeIf(b -> Objects.equals(b.getTitle(), book.getTitle())
                && Objects.equals(b.getAuthor(), book.getAuthor()));
    }

    @Override
    public void update(String originalTitle, Book updatedBook) {
        findByTitle(originalTitle).ifPresent(b -> {
            b.setTitle(updatedBook.getTitle());
            b.setAuthor(updatedBook.getAuthor());
        });
    }

    @Override
    public Optional<Book> findByTitle(String title) {
        return books.stream()
                .filter(b -> Objects.equals(b.getTitle(), title))
                .findFirst();
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books);
    }
}
