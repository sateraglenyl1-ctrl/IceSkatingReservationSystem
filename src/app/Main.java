
package app;

import java.util.Scanner;

import contracts.Reservable;
import model.Reservation;
import model.Schedule;
import model.SkatingPass;
import model.TwoHourPass;
import model.UnlimitedPass;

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
    static int nextReservationNumber = 1;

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

            choice = scanner.nextLine().trim();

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

        // Validate customer name
        String customerName;

        while (true) {
            System.out.print("Enter customer name: ");
            customerName = scanner.nextLine().trim();

            if (!customerName.isEmpty() &&
                customerName.matches("[a-zA-Z][a-zA-Z '-]*")) {
                break;
            }

            System.out.println("\nInvalid customer name.");
            System.out.println("Please enter letters only. Try again.\n");
        }

        // Select ticket package
        viewTicketPackages();

        int passChoice;

        while (true) {
            System.out.print("\nSelect ticket package (1-2): ");
            passChoice = readInteger();

            if (passChoice >= 1 && passChoice <= passes.length) {
                break;
            }

            System.out.println("\nInvalid ticket package. Please select 1 or 2.");
        }

        // Select schedule and validate available slots
        int scheduleChoice;
        int numberOfPeople;

        while (true) {

            viewSchedules();

            while (true) {
                System.out.print("\nSelect schedule (1-5): ");
                scheduleChoice = readInteger();

                if (scheduleChoice >= 1 &&
                    scheduleChoice <= schedules.length) {
                    break;
                }

                System.out.println("\nInvalid schedule. Please select 1 to 5.");
            }

            // Validate number of people
            while (true) {
                System.out.print("\nEnter number of people: ");
                numberOfPeople = readInteger();

                if (numberOfPeople >= 1 && numberOfPeople <= 20) {
                    break;
                }

                System.out.println("\nInvalid number of participants.");
                System.out.println("Please enter between 1 and 20 people.");
            }

            Schedule selectedSchedule = schedules[scheduleChoice - 1];

            // Check schedule availability
            if (numberOfPeople <= selectedSchedule.getAvailableSlots()) {
                break;
            }

            System.out.println("\nNot enough available slots for this schedule.");
            System.out.println("Available slots: " +
                selectedSchedule.getAvailableSlots());
            System.out.println("Please choose another schedule.\n");
        }

        SkatingPass selectedPass = passes[passChoice - 1];
        Schedule selectedSchedule = schedules[scheduleChoice - 1];

        // Calculate total amount
        double totalAmount = selectedPass.getPrice() * numberOfPeople;

        // Display reservation summary
        System.out.println("\n========== RESERVATION SUMMARY ==========");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Ticket Package: " + selectedPass.getPassName());
        System.out.println("Schedule: " + selectedSchedule.getTimeSlot());
        System.out.println("Number of People: " + numberOfPeople);
        System.out.println("Price per Person: PHP " + selectedPass.getPrice());
        System.out.println("-----------------------------------------");
        System.out.println("TOTAL AMOUNT: PHP " + totalAmount);
        System.out.println("=========================================");

        // Ask for confirmation
        String confirmation;

        while (true) {
            System.out.print("\nConfirm reservation? (Y/N): ");
            confirmation = scanner.nextLine().trim();

            if (confirmation.equalsIgnoreCase("Y") ||
                confirmation.equalsIgnoreCase("N")) {
                break;
            }

            System.out.println("\nInvalid input. Please enter Y or N.");
        }

        if (confirmation.equalsIgnoreCase("N")) {
            System.out.println("\nReservation cancelled. No booking was saved.");
            return;
        }

        // Interface reference demonstrating interface-based programming
        Reservable reservableSchedule = selectedSchedule;

        if (reservableSchedule.reserve(numberOfPeople)) {

            Reservation newReservation = new Reservation(
                nextReservationNumber,
                customerName,
                selectedPass,
                selectedSchedule,
                numberOfPeople
            );

            reservations[reservationCount] = newReservation;
            reservationCount++;

            System.out.println("\nReservation successful!");
            System.out.println("Reservation Number: " + nextReservationNumber);

            nextReservationNumber++;

            newReservation.displayReservation();

        } else {
            System.out.println("\nReservation failed!");
            System.out.println("The selected schedule is no longer available.");
        }
    }

    public static void viewReservation() {

        System.out.println("\n--- CUSTOMER RESERVATIONS ---");

        if (reservationCount == 0) {
            System.out.println("No active reservations found.");
            return;
        }

        for (int i = 0; i < reservationCount; i++) {

            System.out.println();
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

        int reservationNumber;

        while (true) {
            System.out.print("\nEnter reservation number to cancel: ");
            reservationNumber = readInteger();

            if (findReservationIndex(reservationNumber) != -1) {
                break;
            }

            System.out.println("\nInvalid reservation number.");
            System.out.println("Please select an existing reservation.");
        }

        int index = findReservationIndex(reservationNumber);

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

            System.out.println("\nReservation #" + reservationNumber +
                " successfully cancelled!");
        } else {
            System.out.println("\nUnable to cancel reservation.");
        }
    }

    // Finds a reservation using its permanent number
    public static int findReservationIndex(int reservationNumber) {

        for (int i = 0; i < reservationCount; i++) {

            if (reservations[i].getReservationNumber() == reservationNumber) {
                return i;
            }
        }

        return -1;
    }

    // Handles invalid number inputs
    public static int readInteger() {

        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
