package no.loopacademy.service;

import no.loopacademy.Data.Book;
import no.loopacademy.Data.Member;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryBorrowingService implements BorrowingService {

    private final Map<Member, List<Book>> borrowedBooks = new HashMap<>();

    @Override
    public void borrow(Member member, Book book) {
        borrowedBooks.computeIfAbsent(member, k -> new ArrayList<>()).add(book);
    }

    @Override
    public void returnBook(Member member, Book book) {
        List<Book> books = borrowedBooks.get(member);
        if (books != null) {
            books.remove(book);
        }
    }

    @Override
    public List<Book> viewBorrowedBooks(Member member) {
        return new ArrayList<>(borrowedBooks.getOrDefault(member, new ArrayList<>()));
    }

    @Override
    public void clearBorrowedBooks(Member member) {
        borrowedBooks.remove(member);
    }
}
