import java.io.*;
import java.util.*;

public class Library {

    private ArrayList<Book> books;
    private final String FILE_NAME = "books.txt";

    public Library() {
        books = new ArrayList<>();
        loadBooks();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully.");
    }

    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available.");
            return;
        }

        for (Book b : books) {
            b.display();
        }
    }

    public Book searchBook(int id) {

        for (Book b : books) {
            if (b.getId() == id) {
                return b;
            }
        }

        return null;
    }

    public void deleteBook(int id) {

        Book b = searchBook(id);

        if (b == null) {
            System.out.println("Book Not Found.");
            return;
        }

        books.remove(b);
        System.out.println("Book Deleted.");
    }

    public void issueBook(int id) {

        Book b = searchBook(id);

        if (b == null) {
            System.out.println("Book Not Found.");
            return;
        }

        if (b.isIssued()) {
            System.out.println("Book Already Issued.");
        } else {
            b.issueBook();
            System.out.println("Book Issued Successfully.");
        }
    }

    public void returnBook(int id) {

        Book b = searchBook(id);

        if (b == null) {
            System.out.println("Book Not Found.");
            return;
        }

        if (!b.isIssued()) {
            System.out.println("Book Already Available.");
        } else {
            b.returnBook();
            System.out.println("Book Returned.");
        }
    }

    public void saveBooks() {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(FILE_NAME))) {

            for (Book b : books) {
                bw.write(b.toString());
                bw.newLine();
            }

            System.out.println("Data Saved.");

        } catch (IOException e) {
            System.out.println("Save Error.");
        }
    }

    public void loadBooks() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {
                books.add(Book.fromString(line));
            }

        } catch (IOException e) {
            System.out.println("Load Error.");
        }
    }

    public int totalBooks() {
        return books.size();
    }

    public int availableBooks() {

        int count = 0;

        for (Book b : books) {
            if (!b.isIssued()) {
                count++;
            }
        }

        return count;
    }

    public int issuedBooks() {

        int count = 0;

        for (Book b : books) {
            if (b.isIssued()) {
                count++;
            }
        }

        return count;
    }

    public void showStatistics() {

        System.out.println("\n===== LIBRARY REPORT =====");
        System.out.println("Total Books     : " + totalBooks());
        System.out.println("Available Books : " + availableBooks());
        System.out.println("Issued Books    : " + issuedBooks());
    }
}