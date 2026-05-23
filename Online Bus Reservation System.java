import java.util.Scanner;

public class BusRes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int availableSeats = 5;

        System.out.println("=== Online Bus Reservation System ===");
        System.out.println("Available Seats: " + availableSeats);

        System.out.print("Enter number of seats to book: ");
        int seats = sc.nextInt();

        if(seats <= availableSeats) {
            availableSeats -= seats;
            System.out.println("Booking Successful!");
            System.out.println("Remaining Seats: " + availableSeats);
        } else {
            System.out.println("Seats not available.");
        }

        sc.close();
    }
}
