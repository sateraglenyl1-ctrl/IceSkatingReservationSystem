
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        String choice;

        do {
            System.out.println("\n====================================");
            System.out.println("   ICE SKATING RESERVATION SYSTEM");
            System.out.println("====================================");
            System.out.println("[1] View Ticket Packages");
            System.out.println("[2] View Available Schedules");
            System.out.println("[3] Book Skating Session");
            System.out.println("[4] View Reservation");
            System.out.println("[5] Cancel Reservation");
            System.out.println("[0] Exit");
            System.out.println("====================================");
            System.out.print("Enter your choice: ");

            choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewTicketPackages();
                    break;

                case "2":
                    viewSchedules();
                    break;

                case "3":
                    bookSession();
                    break;

                case "4":
                    viewReservation();
                    break;

                case "5":
                    cancelReservation();
                    break;

                case "0":
                    System.out.println("\nThank you for using our system!");
                    break;

                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }

        } while (!choice.equals("0"));

        scanner.close();
    }

    public static void viewTicketPackages() {

        System.out.println("\n--- TICKET PACKAGES ---");

        // Parent-class array containing different child-class objects
        SkatingPass[] passes = {
            new TwoHourPass(),
            new UnlimitedPass()
        };

        // Polymorphism: each object uses its own overridden method
        for (SkatingPass pass : passes) {
            System.out.println();
            pass.displayPassDetails();
        }
    }

    public static void viewSchedules() {
        System.out.println("\n--- AVAILABLE SCHEDULES ---");
        System.out.println("1. 10:00 AM - 12:00 PM");
        System.out.println("2. 12:00 PM - 02:00 PM");
        System.out.println("3. 02:00 PM - 04:00 PM");
        System.out.println("4. 04:00 PM - 06:00 PM");
        System.out.println("5. 06:00 PM - 08:00 PM");
    }

    public static void bookSession() {
        System.out.println("\nBooking feature is coming soon!");
    }

    public static void viewReservation() {
        System.out.println("\nReservation viewing feature is coming soon!");
    }

    public static void cancelReservation() {
        System.out.println("\nReservation cancellation feature is coming soon!");
    }
}
