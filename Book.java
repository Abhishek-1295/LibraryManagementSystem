import java.io.Serializable;

public class Book implements Serializable {

    private int id;
    private String title;
    private String author;
    private boolean issued;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return issued;
    }

    public void issueBook() {
        issued = true;
    }

    public void returnBook() {
        issued = false;
    }

    @Override
    public String toString() {
        return id + "," + title + "," + author + "," + issued;
    }

    public static Book fromString(String line) {
        String[] p = line.split(",");
        Book b = new Book(
                Integer.parseInt(p[0]),
                p[1],
                p[2]
        );

        if (Boolean.parseBoolean(p[3])) {
            b.issueBook();
        }

        return b;
    }

    public void display() {
        System.out.println("---------------------------");
        System.out.println("Book ID : " + id);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);
        System.out.println("Status  : " +
                (issued ? "Issued" : "Available"));
    }
}