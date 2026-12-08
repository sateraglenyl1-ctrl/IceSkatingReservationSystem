
public class Reservation {

    private String customerName;
    private SkatingPass skatingPass;
    private Schedule schedule;
    private int numberOfPeople;
    private double totalAmount;

    public Reservation(String customerName, SkatingPass skatingPass,
                       Schedule schedule, int numberOfPeople) {

        this.customerName = customerName;
        this.skatingPass = skatingPass;
        this.schedule = schedule;
        this.numberOfPeople = numberOfPeople;
        this.totalAmount = skatingPass.getPrice() * numberOfPeople;
    }

    public String getCustomerName() {
        return customerName;
    }

    public SkatingPass getSkatingPass() {
        return skatingPass;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void displayReservation() {

        System.out.println("\n========== RESERVATION DETAILS ==========");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Ticket Package: " + skatingPass.getPassName());
        System.out.println("Schedule: " + schedule.getTimeSlot());
        System.out.println("Number of People: " + numberOfPeople);
        System.out.println("Price per Person: PHP " + skatingPass.getPrice());
        System.out.println("-----------------------------------------");
        System.out.println("TOTAL AMOUNT: PHP " + totalAmount);
        System.out.println("=========================================");
    }
}
