package Encapsulation;

public class Book {
    private int bookId;
    private String bookName;
    private String authorName;
    Book(int bookId,String bookName,String authorName)
    {
        this.bookId=bookId;
        this.bookName=bookName;
        this.authorName=authorName;
    }


    public int getBookId()
    {
        return bookId;
    }
    public String getBookName()
    {
        return bookName;
    }
    public String getAuthorName()
    {
        return authorName;
    }


    public void setBookId(int bookId)
    {
        this.bookId=bookId;
    }
    public void setBookName(String bookName)
    {
        this.bookName=bookName;
    }
    public void setAuthorName(String authorName)
    {
        this.authorName=authorName;
    }
    void display()
    {
        System.out.println("BOOD ID:"+bookId+" "+"BOOK NAME:"+bookName+" "+"AUTHOR NAME:"+authorName);
    }
}

