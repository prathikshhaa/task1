package LibraryManagementSystem;

import java.util.ArrayList;

public class Library extends ArrayList<Book> {
    private ArrayList<Book> books;
    private ArrayList<Member> members;


    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addbooks(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public void borrowbook(int bookid) {
        for (Book book : books) {
            if (book.getbookid() == bookid) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    System.out.println("Book borrowed successfully");
                } else {
                    System.out.println("Book already borrowed(Not Available)");
                }
                return;
            }
        }
        System.out.println("Book not available");
    }

    public void returnbook(int bookid) {
        for (Book book : books) {
            if (book.getbookid() == bookid && !book.isAvailable()) {
                book.setAvailable(true);
                System.out.println("Book returned successfully");
                if (book.isAvailable()) {
                    book.setAvailable(true);
                } else {
                    System.out.println("Book wasnt Borrowed");
                }
                return;
            }
        }
        System.out.println("Book with this Id was never Borrowed to Return");
    }

    public void displaybooks() {
        boolean found = false;
        for (Book book : books) {
            if (book.isAvailable()) {
                System.out.println(book.getbookid() + " " + book.gettitle());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Book not available");
        }
    }
    public void displaymembers() {
        if(members.isEmpty()){
            System.out.println("No registered members");
            return;
        }
        for (Member member : members){
            System.out.println(member.getMemberId()+" "+member.getMemberName());
        }
    }

}



