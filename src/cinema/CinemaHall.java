package cinema;

public class CinemaHall {
 private final static char availableSeats='O';
 private final static char bookedSeats='X';
 private String[] moviesNames;
 private char[][] seats;
 private final static double almostFull=0.80;
    public CinemaHall() {
        this.moviesNames= new String[]{"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};
        this.seats=new char[5][6];
        initializeSeats();
    }
    public CinemaHall(String[] moviesNames, int row, int col) {
        if(row>0&&col>0){
            this.seats=new char[row][col];
        }
        this.moviesNames= moviesNames;
        initializeSeats();
    }
    public void showAllMovies() {
        System.out.println("--- Now Showing ---");
        for (int i = 0; i < moviesNames.length; i++) {
            System.out.println((i + 1) + ". " + moviesNames[i]);
        }
    }
    private void initializeSeats() {
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                seats[r][c] = availableSeats;
            }
        }
    }
    public  void displaySeats() {
        int rows = seats.length;
        int cols = seats[0].length;
        System.out.println("--- Cinema Seats ('O' = Available, 'X' = Booked) ---");

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int seatCode = (r + 1) * 10 + (c + 1);
                System.out.println("Seat number: " + seatCode + ": " + seats[r][c] + " (Row " + (r + 1) + ", Column " + (c + 1) + ")");
            }
        }

    }
    public void showSeatCounts() {
        int booked = countBookedSeats();
        int total = getTotalSeats();
        int available = total - booked;

        System.out.println("\n--- Seat Summary ---");
        System.out.println("Booked seats: " + booked);
        System.out.println("Available seats: " + available);
        checkOccupancyWarning();
    }

    public int countBookedSeats() {
        int booked = 0;
        for (char[] row : seats) {
            for (char seat : row) {
                if (seat == bookedSeats) {
                    booked++;
                }
            }
        }
        return booked;
    }

    public int getTotalSeats() {
        return seats.length * seats[0].length;
    }
    public boolean isAlmostFull() {
        return ((double) countBookedSeats() / getTotalSeats()) > almostFull;
    }
    private void checkOccupancyWarning() {
        if (isAlmostFull()) {
            System.out.println("Almost Full");
        }
    }

    private boolean isValidSeat(int row, int col) {
        return row >= 1 && row <= seats.length && col >= 1 && col <= seats[0].length;
    }
    public void bookSeat(int seatCode) {
        int row = seatCode / 10;
        int col = seatCode % 10;

        if (!isValidSeat(row, col)) {
            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[row - 1][col - 1] == bookedSeats) {
            System.out.println("Seat " + seatCode + " is already booked.");
        } else {
            seats[row - 1][col - 1] = bookedSeats;
            System.out.println("Seat " + seatCode + " booked successfully!");
            checkOccupancyWarning();
        }
    }


    public void cancelBooking(int seatCode) {
        int row = seatCode / 10;
        int col = seatCode % 10;

        if (!isValidSeat(row, col)) {
            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[row - 1][col - 1] == availableSeats) {
            System.out.println("Seat " + seatCode + " is not currently booked.");
        } else {
            seats[row - 1][col - 1] = availableSeats;
            System.out.println("Booking for seat " + seatCode + " has been cancelled.");
        }
    }
}
