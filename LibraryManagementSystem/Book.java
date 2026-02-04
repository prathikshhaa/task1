package LibraryManagementSystem;

public class Book {
    private int bookid;
    private String title;
    private String author;
    private boolean isavailable;


    public Book(int bookid,String title,String author){
        this.bookid=bookid;
        this.title=title;
        this.author= this.author;
        this.isavailable=true;

    }
    public int getbookid(){
        return bookid;
    }
    public String gettitle(){
        return title;
    }
    public String getauthor(){
        return author;
    }

    public boolean isAvailable() {
        return isavailable;
    }
    public void setAvailable(boolean available) {
        isavailable=available;
    }
}
