package LibraryManagementSystem;

import java.util.Scanner;

public class Main {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        Library library=new Library();
        int choice;
        do{
            System.out.println("\n1. Add books");
            System.out.println("2. Register Member");
            System.out.println("3. Borrow book");
            System.out.println("4. Return book");
            System.out.println("5. Display books");
            System.out.println("6. Display Members");
            System.out.println("7. Exit");
            System.out.println("Choose an Option(1-7)");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter no of books:");
                    int n = sc.nextInt();
                    for(int i=0;i<n;i++){
                        System.out.println("Enter book id:");
                        int id = sc.nextInt();
                        System.out.println("Enter book name:");
                        String name =sc.next();
                        System.out.println("Enter author name:");
                        String author= sc.next();
                        Book book=new Book(id,name,author);
                        library.addbooks(book);
                    }
                    break;
                case 2:
                    System.out.println("Enter Member id:");
                    int memid= sc.nextInt();
                    System.out.println("Enter Member name:");
                    String memname= sc.next();
                    library.registerMember(new Member(memid,memname));
                    break;
                case 3:
                    System.out.println("Enter bookid to borrow");
                    int borrowid= sc.nextInt();
                    library.borrowbook(borrowid);
                    break;
                case 4:
                    System.out.println("Enter bookid to return:");
                    int returnid=sc.nextInt();
                    library.returnbook(returnid);
                    break;
                case 5:
                    System.out.println("Books in Library:");
                    library.displaybooks();
                    break;
                case 6:
                    System.out.println("Library Members:");
                    library.displaymembers();
                    break;
                case 7:
                    System.out.println("Exiting");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }while (choice!=7);
    }
}
