import java.util.Scanner;

public class Main {
    static Scanner myScanner = new Scanner(System.in);

    public static void main(String[] args) {
        Book[] books = new Book[10];

        books[0] = new Book(1, "978-0000000001", "The Hobbit", false, "");
        books[1] = new Book(2, "978-0000000002", "1984", false, "");
        books[2] = new Book(3, "978-0000000003", "To Kill a Mockingbird", false, "");
        books[3] = new Book(4, "978-0000000004", "The Great Gatsby", false, "");
        books[4] = new Book(5, "978-0000000005", "Moby Dick", false, "");
        books[5] = new Book(6, "978-0000000006", "Pride and Prejudice", false, "");
        books[6] = new Book(7, "978-0000000007", "Harry Potter", false, "");
        books[7] = new Book(8, "978-0000000008", "The Catcher in the Rye", false, "");
        books[8] = new Book(9, "978-0000000009", "The Lord of the Rings", false, "");
        books[9] = new Book(10, "978-0000000010", "The Alchemist", false, "");

        boolean keepGoing = true;
        do {
            String prompt = """
                      Main Menu
                    1.Show available books
                    2.Show checked out books
                    3.Exit this awesome application
                    
                    PLease enter your selection
                    """;
            System.out.println(prompt);
            String userSelection = myScanner.nextLine();
            switch (userSelection) {
                case "1":
                    availableMenu(books);
                    break;
                case"2":
                    checkedOutMenu(books);
                    break;
                case"3":
                    keepGoing = false;
                    break;
                default:
                    System.err.println("Invalid Selection");
            }

            }while(keepGoing);
        }
        public static void availableMenu (Book[]boo){
            System.out.println("\nShow Available Book Menu");
            System.out.println("ID\tISBN\t\t\tTitle");
            for (int i = 0; i < boo.length; i++) {
                if (!boo[i].isCheckedOut) {
                    System.out.print(boo[i].id + "\t");
                    System.out.print(boo[i].isbn + "\t");
                    System.out.println(boo[i].title + "\t\t");
                }
            }
            String prompt = """
                    1. Check out a book
                    2. Exit to main menu
                    Enter your selection
                    """;
            System.out.println();
            System.out.println(prompt);
            String userSelection = myScanner.nextLine();
            boolean stopCode = true;
            while (stopCode) {
                if (userSelection.equals("1")) {
                    System.out.println("Enter the ID number of the book you would like to check out");
                    userSelection = myScanner.nextLine();
                    int id = Integer.parseInt(userSelection);

                    System.out.println("Enter your name");
                    String name = myScanner.nextLine();

                    boo[id-1].isCheckedOut = true;
                    boo[id-1].checkedOutto = name;
                    stopCode = false;

                } else if (userSelection.equals("2")) {
                    break;
                } else {
                    System.out.println("Invalid Selection");
                    break;
                }
            }


        }
        public static void checkedOutMenu(Book[] boo) {
            System.out.println("\nChecked out Books menu");
            System.out.println("ID\tISBN\t\t\tTitle\t\tChecked out to");
            for(int i =0; i < boo.length; i++)
                if(boo[i].isCheckedOut == true) {
                    System.out.print(boo[i].id + "\t");
                    System.out.print(boo[i].isbn + "\t");
                    System.out.print(boo[i].title + "\t\t");
                    System.out.println(boo[i].checkedOutto + "\t\t\t");
                }

            String prompt = """
                    1.Check in a book
                    2.Exit to Main Menu
                    """;
            System.out.println();
            System.out.println(prompt);
            String userSelection = myScanner.nextLine();

            if(userSelection.equals("1")){
                System.out.println("Enter the ID of the book you would like to check out");
                userSelection = myScanner.nextLine();
                int id = Integer.parseInt(userSelection);

                boo[id-1].isCheckedOut = false;
                boo[id-1].checkedOutto = "";
            } else if (userSelection.equals("2")) {
                return;
            } else {
                System.out.println("Invalid Selection");
            }


        }
    }
