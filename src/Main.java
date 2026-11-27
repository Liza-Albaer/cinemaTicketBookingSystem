import java.util.Scanner;
import cinema.CinemaHall;
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CinemaHall hall = createCinemaHall(scanner);

        int choice;
        do {
            printMenu();
            choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1 -> hall.displaySeats();
                case 2 -> hall.bookSeat(readInt(scanner, "Enter seat number : "));
                case 3 -> hall.cancelBooking(readInt(scanner, "Enter seat number to cancel : "));
                case 4 -> hall.showAllMovies();
                case 5 -> hall.showSeatCounts();
                case 0 -> System.out.println("Thank you for using the Cinema Ticket Booking System. Goodbye!");
                default -> System.out.println("Invalid menu choice. Please try again.");
            }
            System.out.println();
        } while (choice != 0);

        scanner.close();
    }

    private static CinemaHall createCinemaHall(Scanner scanner) {
        System.out.print("Use custom rows, columns, and movies ? (y/n): ");
        String mode = scanner.nextLine().trim().toLowerCase();

        if (!mode.equals("y") && !mode.equals("yes")) {
            return new CinemaHall();
        }

        int rows = readPositiveInt(scanner, "Enter number of rows: ");
        int cols = readPositiveInt(scanner, "Enter number of columns : ");

        int movieCount = readPositiveInt(scanner, "Enter number of movies: ");
        String[] movieNames = new String[movieCount];
        for (int i = 0; i < movieCount; i++) {
            System.out.print("Enter movie #" + (i + 1) + " name: ");
            movieNames[i] = scanner.nextLine().trim();
        }

        return new CinemaHall(movieNames,rows, cols);
    }

    private static void printMenu() {
        System.out.println("=== Main Menu ===");
        System.out.println("1. Display Seats");
        System.out.println("2. Book Seat");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Show all movies.");
        System.out.println("5. Show number of available and booked seats");
        System.out.println("0. Exit");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Value must be greater than 0.");
        }
    }
}