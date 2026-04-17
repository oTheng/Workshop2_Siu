import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;

//This template is to help you know where certain code should live
//This is to help you along if you're stuck
public class Main {
    public static void main(String[] args) {
        //You will only need ONE scanner
        Scanner scanner = new Scanner(System.in);
        Book[] books = {
                new Book(0, "", false, "The Lost Forest", "978-1000000001"),
                new Book(1, "", false, "Java Basics", "978-1000000002"),
                new Book(2, "", false, "The Silent River", "978-1000000003"),
                new Book(3, "", false, "History of Time", "978-1000000004"),
                new Book(4, "", false, "Mystery at Dawn", "978-1000000005"),
                new Book(5, "", false, "Coding Made Easy", "978-1000000006"),
                new Book(6, "", false, "Ocean Secrets", "978-1000000007"),
                new Book(7, "", false, "World Atlas", "978-1000000008"),
                new Book(8, "", false, "Hidden Truths", "978-1000000009"),
                new Book(9, "", false, "Learning Arrays", "978-1000000010"),
                new Book(10, "", false, "Moonlight Path", "978-1000000011"),
                new Book(11, "", false, "Science Today", "978-1000000012"),
                new Book(12, "", false, "The Final Hour", "978-1000000013"),
                new Book(13, "", false, "Math for Beginners", "978-1000000014"),
                new Book(14, "", false, "Castle in the Sky", "978-1000000015"),
                new Book(15, "", false, "Programming Logic", "978-1000000016"),
                new Book(16, "", false, "Desert Storm", "978-1000000017"),
                new Book(17, "", false, "Art of Design", "978-1000000018"),
                new Book(18, "", false, "Winter Dreams", "978-1000000019"),
                new Book(19, "", false, "Data Structures", "978-1000000020")
        };

        // Create 20 Book objects manually in an array
        //Or have ChatGPT help you

        //This while loop runs forever
        //That means the program will run until we tell it to stop.
        while (true) {
            for (int i = 0; i < 3;) {
                //Show a menu to the user
                //Use the scanner to take in the user input
                //For example
                if(i==0) {
                    System.out.println("\n=== BOOK STORE HOME SCREEN ===");
                    System.out.println("1. Show Available Books");
                    System.out.println("2. Show Checked Out Books");
                    System.out.println("3. Exit");
                    System.out.print("Enter your choice: ");

                    int userInput = scanner.nextInt();
                    //Now use if statements depending on what the person typed
                    //How many possibilities are there? Write your if statement structure first
                    if (userInput == 1) {
                        for (Book displayBook : books) {
                            displayBook.toString();
                            System.out.println(displayBook.toString());
                        }
                        System.out.println("1. Check Out A Book");
                        System.out.println("2. Homepage");
                        userInput = scanner.nextInt();
                        if (userInput == 2) {

                        }
                        if(userInput == 1){
                            System.out.println("Choose a book from their ID");
                            int intInput = scanner.nextInt();
                            String stringInput = scanner.nextLine();
                            Book book = books[intInput];
                            System.out.println("you choose: " +books[intInput]);
                            books[intInput].setCheckedOut(true);
                            System.out.println("What is your name");
                            book.checkOut(stringInput);
                        }
                    }
                    if(userInput == 2){
                        for(Book book : books){
                            if(book.isCheckedOut()){
                                book.toString();
                                System.out.println("CHECKED OUT: "+book.toString());
                            }

                        }
                        System.out.println("1. Check in a Book");
                        System.out.println("2. Homepage");
                        userInput = scanner.nextInt();
                        if(userInput == 2){
                        }
                        if(userInput == 1){
                            for(Book book : books) {
                                if (book.isCheckedOut()) {
                                    System.out.println("BOOKS NEED TO CHECK IN: " + book.toString());
                                }

                                if (book.isCheckedOut()) {
                                    System.out.println("Which book you want to check in? Give me the ID number.");
                                    int intInput = scanner.nextInt();
                                   // Book book = books[intInput];
                                    books[intInput].setCheckedOut(false);
                                    book.checkIn();
                                }


                            }
                        }
                    }
                    if(userInput == 3){
                        System.exit(0);
                    }
                }

            }

        }
                    //Loop through your array of books and use if statements
                    //Do we show all books? Only checked-in books?

                    //How do we exit the program?
        //This command kills the program at whatever point its at.
    }
}


