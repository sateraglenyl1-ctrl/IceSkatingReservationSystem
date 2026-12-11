
public static void viewReservation() {

    System.out.println("\n========================================");
    System.out.println("       CHECK RESERVATION DETAILS");
    System.out.println("========================================");

    if (!hasReservation) {
        System.out.println("\nNo active reservation found.");
        System.out.println("Please book a skating session first.");
        System.out.println("========================================");
        return;
    }

    System.out.println("\nReservation Information");
    System.out.println("----------------------------------------");

    System.out.println("Reservation No.      : " + reservationNumber);
    System.out.println("Customer Name        : " + customerName);
    System.out.println("Ticket Package       : " + selectedPass);
    System.out.println("Price Per Person     : PHP " + ticketPrice);
    System.out.println("Number of Participants: " + participants);
    System.out.println("Arrival Schedule     : " + selectedSchedule);

    System.out.println("----------------------------------------");
    System.out.printf("Total Payment        : PHP %.2f%n", totalPayment);
    System.out.println("Reservation Status   : CONFIRMED");

    System.out.println("========================================");
    System.out.println("Thank you for choosing our Ice Skating!");
}
