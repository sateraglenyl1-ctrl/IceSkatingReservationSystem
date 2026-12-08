
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    // Available ticket packages
    static SkatingPass[] passes = {
        new TwoHourPass(),
        new UnlimitedPass()
    };

    // Available skating schedules
    static Schedule[] schedules = {
        new Schedule("10:00 AM - 12:00 PM", 30),
        new Schedule("12:00 PM - 02:00 PM", 30),
        new Schedule("02:00 PM - 04:00 PM", 30),
        new Schedule("04:00 PM - 06:00 PM", 30),
        new Schedule("06:00 PM - 08:00 PM", 30)
    };

    // Reservation records
    static Reservation[] reservations = new Reservation[100];
    static int reservationCount = 0;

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

        for (SkatingPass pass : passes) {
            System.out.println();
            pass.displayPassDetails();
        }
    }

    public static void viewSchedules() {

        System.out.println("\n--- AVAILABLE SCHEDULES ---");

        for (int i = 0; i < schedules.length; i++) {
            System.out.println("\n[" + (i + 1) + "]");
            schedules[i].displaySchedule();
        }
    }

    public static void bookSession() {

        if (reservationCount >= reservations.length) {
            System.out.println("\nReservation limit reached.");
            return;
        }

        System.out.println("\n--- BOOK SKATING SESSION ---");

        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine().trim();

        if (customerName.isEmpty()) {
            System.out.println("\nCustomer name cannot be empty.");
            return;
        }

        viewTicketPackages();

        System.out.print("\nSelect ticket package (1-2): ");
        int passChoice = readInteger();

        if (passChoice < 1 || passChoice > passes.length) {
            System.out.println("\nInvalid ticket package.");
            return;
        }

        viewSchedules();

        System.out.print("\nSelect schedule (1-5): ");
        int scheduleChoice = readInteger();

        if (scheduleChoice < 1 || scheduleChoice > schedules.length) {
            System.out.println("\nInvalid schedule.");
            return;
        }

        System.out.print("\nEnter number of people: ");
        int numberOfPeople = readInteger();

        if (numberOfPeople <= 0) {
            System.out.println("\nNumber of people must be at least 1.");
            return;
        }

        SkatingPass selectedPass = passes[passChoice - 1];
        Schedule selectedSchedule = schedules[scheduleChoice - 1];

        // Interface reference demonstrating interface-based programming
        Reservable reservableSchedule = selectedSchedule;

        if (reservableSchedule.reserve(numberOfPeople)) {

            Reservation newReservation = new Reservation(
                customerName,
                selectedPass,
                selectedSchedule,
                numberOfPeople
            );

            reservations[reservationCount] = newReservation;
            reservationCount++;

            System.out.println("\nReservation successful!");
            System.out.println("Reservation Number: " + reservationCount);

            newReservation.displayReservation();

        } else {
            System.out.println("\nReservation failed!");
            System.out.println("Not enough available slots.");
        }
    }

    public static void viewReservation() {

        System.out.println("\n--- CUSTOMER RESERVATIONS ---");

        if (reservationCount == 0) {
            System.out.println("No active reservations found.");
            return;
        }

        for (int i = 0; i < reservationCount; i++) {

            System.out.println("\nReservation Number: " + (i + 1));

            reservations[i].displayReservation();
        }
    }

    public static void cancelReservation() {

        System.out.println("\n--- CANCEL RESERVATION ---");

        if (reservationCount == 0) {
            System.out.println("No reservations available to cancel.");
            return;
        }

        viewReservation();

        System.out.print("\nEnter reservation number to cancel: ");
        int reservationNumber = readInteger();

        if (reservationNumber < 1 ||
            reservationNumber > reservationCount) {

            System.out.println("\nInvalid reservation number.");
            return;
        }

        int index = reservationNumber - 1;

        Reservation selectedReservation = reservations[index];

        // Restore the available schedule slots
        Reservable reservableSchedule =
            selectedReservation.getSchedule();

        boolean cancelled = reservableSchedule.cancel(
            selectedReservation.getNumberOfPeople()
        );

        if (cancelled) {

            // Remove the cancelled reservation from the array
            for (int i = index; i < reservationCount - 1; i++) {
                reservations[i] = reservations[i + 1];
            }

            reservations[reservationCount - 1] = null;
            reservationCount--;

            System.out.println("\nReservation successfully cancelled!");
        } else {
            System.out.println("\nUnable to cancel reservation.");
        }
    }

    // Handles invalid number inputs
    public static int readInteger() {

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
