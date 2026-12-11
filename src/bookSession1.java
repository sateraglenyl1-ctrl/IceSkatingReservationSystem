
public static void bookSession() {

    if (hasReservation) {
        System.out.println("\nYou already have an active reservation.");
        System.out.println("Please cancel it before making another booking.");
        return;
    }

    System.out.println("\n========== BOOK SKATING SESSION ==========");

    // 1. Enter customer name
    System.out.print("Enter customer name: ");
    customerName = scanner.nextLine().trim();

    if (customerName.isEmpty() || !customerName.matches("[a-zA-Z ]+")) {
        System.out.println("Invalid name. Please enter letters only.");
        return;
    }

    // 2. Select ticket package
    System.out.println("\n--- SELECT TICKET PACKAGE ---");
    System.out.println("[1] 2-Hour Pass - PHP 300 per person");
    System.out.println("[2] Unlimited Day Pass - PHP 500 per person");

    System.out.print("Enter choice: ");
    String passChoice = scanner.nextLine().trim();

    if (passChoice.equals("1")) {
        selectedPass = "2-Hour Pass";
        ticketPrice = 300;
    } else if (passChoice.equals("2")) {
        selectedPass = "Unlimited Day Pass";
        ticketPrice = 500;
    } else {
        System.out.println("Invalid ticket package. Booking cancelled.");
        return;
    }

    // 3. Enter number of participants
    System.out.print("\nEnter number of participants: ");
    String participantInput = scanner.nextLine().trim();

    int participants;

    try {
        participants = Integer.parseInt(participantInput);

        if (participants <= 0) {
            System.out.println("Number of participants must be greater than zero.");
            return;
        }

        if (participants > 20) {
            System.out.println("Maximum booking limit is 20 participants.");
            return;
        }

    } catch (NumberFormatException e) {
        System.out.println("Invalid input. Please enter a valid whole number.");
        return;
    }

    // 4. Select skating schedule
    System.out.println("\n--- AVAILABLE SKATING SCHEDULES ---");
    viewSchedules();

    System.out.print("\nEnter schedule number: ");
    String scheduleChoice = scanner.nextLine().trim();

    switch (scheduleChoice) {
        case "1":
            selectedSchedule = "10:00 AM - 12:00 PM";
            break;
        case "2":
            selectedSchedule = "12:00 PM - 02:00 PM";
            break;
        case "3":
            selectedSchedule = "02:00 PM - 04:00 PM";
            break;
        case "4":
            selectedSchedule = "04:00 PM - 06:00 PM";
            break;
        case "5":
            selectedSchedule = "06:00 PM - 08:00 PM";
            break;
        default:
            System.out.println("Invalid schedule. Booking cancelled.");
            return;
    }

    // 5. Calculate total payment
    double totalPayment = ticketPrice * participants;

    // 6. Display booking summary
    System.out.println("\n========== BOOKING SUMMARY ==========");
    System.out.println("Customer Name: " + customerName);
    System.out.println("Ticket Package: " + selectedPass);
    System.out.println("Price Per Person: PHP " + ticketPrice);
    System.out.println("Number of Participants: " + participants);
    System.out.println("Arrival Schedule: " + selectedSchedule);
    System.out.println("-------------------------------------");
    System.out.println("TOTAL PAYMENT: PHP " + totalPayment);
    System.out.println("=====================================");

    // 7. Confirm booking
    System.out.print("\nConfirm reservation? (Y/N): ");
    String confirmation = scanner.nextLine().trim();

    if (!confirmation.equalsIgnoreCase("Y")) {
        System.out.println("\nBooking cancelled. No reservation was created.");
        return;
    }

    // 8. Generate reservation number
    reservationNumber = "ICE-" + System.currentTimeMillis() % 100000;

    hasReservation = true;

    // 9. Display confirmation
    System.out.println("\n========== BOOKING CONFIRMED ==========");
    System.out.println("Reservation No.: " + reservationNumber);
    System.out.println("Customer Name: " + customerName);
    System.out.println("Ticket Package: " + selectedPass);
    System.out.println("Number of Participants: " + participants);
    System.out.println("Arrival Schedule: " + selectedSchedule);
    System.out.println("Total Payment: PHP " + totalPayment);
    System.out.println("Status: CONFIRMED");
    System.out.println("=======================================");
}
