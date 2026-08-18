package no.loopacademy;

import no.loopacademy.Data.Book;
import no.loopacademy.Data.Member;
import no.loopacademy.repository.BookRepository;
import no.loopacademy.repository.InMemoryBookRepository;
import no.loopacademy.repository.InMemoryMemberRepository;
import no.loopacademy.repository.MemberRepository;
import no.loopacademy.service.BorrowingService;
import no.loopacademy.service.InMemoryBorrowingService;

import java.util.List;

/**
 * Facade coordinating book/member repositories and the borrowing service.
 * Depends only on their abstractions, so any implementation can be substituted.
 */
public class LibraryManager {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowingService borrowingService;

    public LibraryManager() {
        this(new InMemoryBookRepository(), new InMemoryMemberRepository(), new InMemoryBorrowingService());
    }

    public LibraryManager(BookRepository bookRepository, MemberRepository memberRepository, BorrowingService borrowingService) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.borrowingService = borrowingService;
    }

    public void addBook(Book book) {
        bookRepository.add(book);
    }

    public void removeBook(Book book) {
        bookRepository.remove(book);
    }

    public void updateBook(String originalTitle, Book updatedBook) {
        bookRepository.update(originalTitle, updatedBook);
    }

    public Book findBook(String title) {
        return bookRepository.findByTitle(title).orElse(null);
    }

    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

    public void registerMember(Member member) {
        memberRepository.register(member);
    }

    public void removeMember(Member member) {
        memberRepository.remove(member);
        borrowingService.clearBorrowedBooks(member);
    }

    public void updateMember(String memberId, Member updatedMember) {
        memberRepository.update(memberId, updatedMember);
    }

    public Member findMember(String memberId) {
        return memberRepository.findById(memberId).orElse(null);
    }

    public List<Member> getMembers() {
        return memberRepository.findAll();
    }

    public void borrowBook(Member member, Book book) {
        borrowingService.borrow(member, book);
    }

    public void returnBook(Member member, Book book) {
        borrowingService.returnBook(member, book);
    }

    public List<Book> viewBorrowedBooks(Member member) {
        return borrowingService.viewBorrowedBooks(member);
    }
}
