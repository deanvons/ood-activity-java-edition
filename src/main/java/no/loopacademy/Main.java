package no.loopacademy;

import no.loopacademy.Data.Book;
import no.loopacademy.Data.Member;
import no.loopacademy.manager.BookManager;
import no.loopacademy.manager.BorrowingManager;
import no.loopacademy.manager.MemberManager;

public class Main {
    public static void main(String[] args) {
        BookManager bookManager = new BookManager();
        MemberManager memberManager = new MemberManager();
        BorrowingManager borrowingManager = new BorrowingManager();

        Book book = new Book("Clean Code", "Robert C. Martin");
        bookManager.addBook(book);

        Member member = new Member("Ada Lovelace", "M1");
        memberManager.registerMember(member);

        borrowingManager.borrowBook(member, book);
        System.out.println(member.getName() + " has borrowed: " + borrowingManager.viewBorrowedBooks(member));

        // Removing a member is a cross-cutting concern, so Main coordinates
        // both managers instead of either manager knowing about the other.
        memberManager.removeMember(member);
        borrowingManager.clearBorrowedBooks(member);
    }
}