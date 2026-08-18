package no.loopacademy.repository;

import no.loopacademy.Data.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {
    void add(Book book);
    void remove(Book book);
    void update(String originalTitle, Book updatedBook);
    Optional<Book> findByTitle(String title);
    List<Book> findAll();
}
