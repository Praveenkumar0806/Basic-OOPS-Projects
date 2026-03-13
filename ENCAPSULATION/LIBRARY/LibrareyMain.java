package Encapsulation;
import java.util.Scanner;
import java.util.ArrayList;
public class LibrareyMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> list = new ArrayList<>();
        while (true) {
            System.out.println("1.ADD BOOKS");
            System.out.println("2.REMOVE BOOKS");
            System.out.println("3.VIEW BOOKS");
            System.out.println("4.EXIT");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("ADDING BOOK SYSTEM");
                    System.out.println("Enter a BookId");
                    int bookId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter a BookName");
                    String bookName = sc.nextLine();
                    System.out.println("Enter a AuthorName");
                    String authorName = sc.nextLine();
                    Book b = new Book(bookId, bookName, authorName);
                    list.add(b);
                    System.out.println("BOOK ADDED SUCCESSFULLY !..");
                    break;
                case 2:
                    System.out.println("REMOVING BOOKS");
                    System.out.println("Enter a RemovebookId");
                    int removeId = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i).getBookId() == removeId) {
                            list.remove(i);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Books Not Found!..");
                    } else {
                        System.out.println("BOOK REMOVED SUCCESSFULLY!..");
                    }
                    break;
                case 3:
                    if (!list.isEmpty()) {
                        for (Book book : list) {
                            book.display();
                        }
                    } else {
                        System.out.println("NO BOOKS AVAILABLE!..");
                    }
                    System.out.println("VIEWING BOOKS SUCCESSFULLY !..");
                    break;
                case 4:

                    System.exit(0);
                    break;
                default:
                    System.out.println("INVALID OPTION !..");
                    break;
            }
        }
    }
}

