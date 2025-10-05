public class MovieTheater {
    private char[][] seats;

    public MovieTheater(int rows, int cols) {
        seats = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                seats[i][j] = 'O';
            }
        }
    }

    public void displaySeats() {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void reserveSeat(int row, int col) {
        if (seats[row][col] == 'O') {
            seats[row][col] = 'X';
        } else {
            System.out.println("Seat already taken");
            for (int i = 0; i < seats.length; i++) {
                for (int j = 0; j < seats[i].length; j++) {
                    if (seats[i][j] == 'O') {
                        System.out.println("Available seat at row " + i + ", col " + j);
                        return;
                    }
                }
            }
        }
    }

    public void cancelSeat(int row, int col) {
        if (seats[row][col] == 'X') {
            seats[row][col] = 'O';
            System.out.println("Reservation canceled");
        } else {
            System.out.println("That seat is not reserved");
        }
    }

    public static void main(String[] args) {
        MovieTheater theater = new MovieTheater(5, 8);
        
        theater.displaySeats();
        System.out.println();
        
        theater.reserveSeat(2, 3);
        theater.displaySeats();
        System.out.println();
        
        theater.reserveSeat(2, 3);
        theater.displaySeats();
        System.out.println();
        
        theater.cancelSeat(2, 3);
        theater.displaySeats();
        System.out.println();
        
        theater.cancelSeat(1, 1);
        theater.displaySeats();
    }
}
