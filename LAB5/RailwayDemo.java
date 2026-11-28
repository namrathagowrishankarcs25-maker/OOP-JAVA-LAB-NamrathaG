import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean[] seats = new boolean[5];

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo > seats.length) {
            throw new IllegalArgumentException("Invalid seat number! Choose between 1 and " + seats.length + ".");
        }
        if (seats[seatNo - 1]) {
            throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked.");
        }
        seats[seatNo - 1] = true;
        System.out.println("Seat " + seatNo + " reserved successfully.");
    }
}

public class RailwayDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation res = new Reservation();

        for (int i = 1; i <= 5; i++) {
            try {
                System.out.print("\nAttempt " + i + " - Enter seat number (1-5): ");
                int seat = sc.nextInt();
                res.reserveSeat(seat);
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Booking Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Range Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Input Error: Please enter a valid integer.");
                sc.nextLine();
            } finally {
                System.out.println("Transaction " + i + " completed.");

            }
        }
        sc.close();
                       
 System.out.println("\nNAME: Namratha\tUSN:1WN25CS142");
    }
}