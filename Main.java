import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        Library library = new Library();
        seedData(library);

        boolean running = true;
        while (running){
            printMenu();
            int choice = readInt("Pick your choice of entertainment!: ", 0, 8);

            switch (choice){
                case 1:
                    addBook(library);
                    break;
                case 2:
                    addMovie(library);
                    break;
                case 3: 
                    addVideoGame(library);
                    break;
                case 4:
                    library.sortByTitle();
                    System.out.println("Sorted by title.");
                    break;
                case 5:
                    library.sortByYear();
                    System.out.println("Sorted by year.");
                    break; 
                case 6:
                    library.sortByRating();
                    System.out.println("Sorted by rating (high to low).");
                    break;
                case 7: 
                    library.displayAll();
                    break;
                case 8: 
                    calculateLateFee(library);
                    break;
                case 0:
                    running = false;
                    break;
                default: 
                    System.out.println("Invalid option.");
                
            }
        }
        System.out.println("Goodbye!!");
    }

    private static void printMenu() {
        System.out.println("\n====== Library System ======");
        System.out.println("1. Add Book");
        System.out.println("2. Add Movie");
        System.out.println("3. Add Video Game");
        System.out.println("4. Sort by title");
        System.out.println("5. Sort by year");
        System.out.println("6. Sort by rating");
        System.out.println("7. Display all items");
        System.out.println("8. Calculate late fee");
        System.out.println("0. Exit");
    }
    private static void addBook(Library library) {
        String title = readString("Title: ");
        int year = readInt("Year: ", 1000, 2100);
        double rating = readDouble("Rating (between 0-10): ", 0, 10);
        String author = readString("Author: ");
        int pages = readInt("Total Page Count: ", 1, 10000);
        library.addItem(new Book(title, year, rating, author, pages));
        System.out.println("Book has been added to the system!");
    }

    private static void addMovie(Library library) {
        String title = readString("Title: ");
        int year = readInt("Year: ", 1888, 2100);
        double rating = readDouble("Rating (between 0-10): ", 0, 10);
        String director = readString("Director: ");
        int runtime = readInt("Total Runtime(minutes): ", 1, 1000);
        library.addItem(new Movie(title, year, rating, director, runtime));
        System.out.println("Movie has been added to the system!");
    }

        private static void addVideoGame(Library library) {
        String title = readString("Title: ");
        int year = readInt("Year: ", 1500, 2100);
        double rating = readDouble("Rating (between 0-10): ", 0, 10);
        String developer = readString("Developer: ");
        String platform = readString("Platform: ");
        String esrb = readString("ESRB rating ( E, E10+, T, M ): ");
        library.addItem(new VideoGame(title, year, rating, developer, platform, esrb));
        System.out.println("Videogame has been added to the system!");
    }

    private static void calculateLateFee(Library library){
        if (library.size() == 0) {
            System.out.println("No items in the library");
            return;
        
        }
        library.displayAll();
        int index = readInt("Item number: ", 1, library.size());
        int days = readInt("Days late: ", 0, 365);
        MediaItem item = library.getItem(index - 1);
        //we will use polymorphism to correctly calculate the late fee based on the type
        System.out.printf("Late fee for \"%s\" (%s): $%.2f%n",item.getTitle(), item.getType(), item.calculateLateFee(days));
    }

    private static String readString(String prompt){
        while(true){
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            if(!s.isEmpty()) {
                return s;
            }
            System.out.println("Input must not be empty");

        }
    }
    private static int readInt(String prompt, int min, int max) {
        while (true){
            System.out.print(prompt);
            try{
                int n = Integer.parseInt(scanner.nextLine().trim());
                if (n >= min && n <= max){
                    return n;
                }
                System.out.println("Enter a number between " + min + "and " + max + ".");

            }catch (NumberFormatException e){
                System.out.println("Invalid number.");
            }
        }
    }
    private static double readDouble(String prompt, double min, double max) {
        while (true) {
            System.out.println(prompt);
            try{
                double d = Double.parseDouble(scanner.nextLine().trim());
                if (d >= min && d <= max){
                    return d;
                }
                System.out.println("Eneter a value between " + min + " and " + max + ".");
            }catch (NumberFormatException e) {
                System.out.println("Invalid number. ");
            }
        }
    }

private static void seedData(Library library) {
    library.addItem(new Book("1984", 1949, 8.4, "George Orwell", 338));
    library.addItem(new Movie("Donnie Darko", 2001, 8.0, "Richard Kelly", 113));
    library.addItem(new Movie("Bugonia", 2025, 8.7, "Yorgos Lanthimos", 118));
    library.addItem(new VideoGame("Grand Theft Auto 6", 2026, 9.8, "Rockstar Games", "PS5, Xbox", "M"));
 
    }
}