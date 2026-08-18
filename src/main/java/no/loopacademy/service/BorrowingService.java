package no.loopacademy.service;

import no.loopacademy.Data.Book;
import no.loopacademy.Data.Member;

import java.util.List;

public interface BorrowingService {
    void borrow(Member member, Book book);
    void returnBook(Member member, Book book);
    List<Book> viewBorrowedBooks(Member member);
    void clearBorrowedBooks(Member member);
}
