import java.util.Scanner;

public class Book {
    //put in your properties, constructor, getters/setters
    private int id;
    private String isbn;
    private String title;
    private boolean isCheckedOut;
    private String checkedOutTo;

    //these are the custom methods you'll need to check in and
    //check out a book.

    public Book(int id, String checkedOutTo, boolean isCheckedOut, String title, String isbn) {
        this.id = id;
        this.checkedOutTo = checkedOutTo;
        this.isCheckedOut = isCheckedOut;
        this.title = title;
        this.isbn = isbn;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCheckedOutTo() {
        return checkedOutTo;
    }

    public void setCheckedOutTo(String checkedOutTo) {
        this.checkedOutTo = checkedOutTo;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isCheckedOut() {
        return isCheckedOut;
    }

    public void setCheckedOut(boolean checkedOut) {
        isCheckedOut = checkedOut;
    }


    public void checkOut(String name) {
        Scanner scanner = new Scanner(System.in);
        String name1 = scanner.nextLine();
        setCheckedOutTo(name1);
    }

    public void checkIn() {
        setCheckedOutTo("");
    }

    @Override
    public String toString() {
        return "Book - " +
                " ID = " + id +
                ", ISBN = '" + isbn + '\'' +
                ", TITLE = '" + title + '\'' +
                ", isCHECKEDout = " + isCheckedOut +
                ", CHECKEDoutto = '" + checkedOutTo + '\'' +
                ' '+'\n';
    }
}
