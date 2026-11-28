import java.util.Scanner;

class Book {
    int bookId;
    String title, author;
    double price;
    static int bookCount = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        bookCount++;
    }

    void display() {
        System.out.println("ID: " + bookId + " | Title: " + title + " | Author: " + author + " |  Price: Rs." + price);
    }

    static Book search(Book[] books, int id) {
        for (Book b : books) {
            if (b.bookId == id) return b;
        }
        return null;
    }

    static Book search(Book[] books, String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) return b;
        }
        return null;
    }
     Book getCostlier(Book other) {
        return (this.price >= other.price) ? this : other;
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nBook " + (i + 1) + " details:");
            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Title: ");
            String title = sc.nextLine();
            System.out.print("Author: ");
            String author = sc.nextLine();
            System.out.print("Price: ");
            double price = sc.nextDouble();
            books[i] = new Book(id, title, author, price);
        }

        System.out.println("\n--- All Books (Total Created: " + Book.bookCount + ") ---");
        for (Book b : books) b.display();

        System.out.print("\nEnter Book ID to search: ");
        Book foundById = Book.search(books, sc.nextInt());
        if (foundById != null) foundById.display();
        else System.out.println("Book not found.");
        sc.nextLine();

        System.out.print("Enter Title to search: ");
        Book foundByTitle = Book.search(books, sc.nextLine());
        if (foundByTitle != null) foundByTitle.display();
        else System.out.println("Book not found.");

        if (n >= 2) {
            System.out.println("\n--- Costlier between Book 1 and Book 2 ---");
            books[0].getCostlier(books[1]).display();
        }System.out.println("\nNAME: Namratha\nUSN:1WN25CS142");

        sc.close();
         }}