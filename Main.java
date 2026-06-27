import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            Library library = new Library();
            boolean running = true;

            while (running) {

                System.out.println("\n====== LIBRARY MANAGEMENT SYSTEM ======");

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Statistics");
            System.out.println("8. Save Data");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    library.addBook(
                            new Book(id, title, author));

                    break;

                case 2:

                    library.viewBooks();
                    break;

                case 3:

                    System.out.print("Enter Book ID: ");

                    int searchId = sc.nextInt();

                    Book found =
                            library.searchBook(searchId);

                    if (found == null) {
                        System.out.println("Book Not Found.");
                    } else {
                        found.display();
                    }

                    break;

                case 4:

                    System.out.print("Enter Book ID: ");

                    int issueId = sc.nextInt();

                    library.issueBook(issueId);

                    break;

                case 5:

                    System.out.print("Enter Book ID: ");

                    int returnId = sc.nextInt();

                    library.returnBook(returnId);

                    break;

                case 6:

                    System.out.print("Enter Book ID: ");

                    int deleteId = sc.nextInt();

                    library.deleteBook(deleteId);

                    break;

                case 7:

                    library.showStatistics();

                    break;

                case 8:

                    library.saveBooks();

                    break;

                case 9:

                    library.saveBooks();

                    System.out.println("Thank You.");

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}
}