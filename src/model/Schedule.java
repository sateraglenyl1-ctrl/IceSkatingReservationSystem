package model;

import contracts.Reservable;

public class Schedule implements Reservable {

    private String timeSlot;
    private int capacity;
    private int availableSlots;

    public Schedule(String timeSlot, int capacity) {
        this.timeSlot = timeSlot;
        this.capacity = capacity;
        this.availableSlots = capacity;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getAvailableSlots() {
        return availableSlots;
    }

    @Override
    public boolean reserve(int numberOfPeople) {
        if (numberOfPeople <= 0 || numberOfPeople > availableSlots) {
            return false;
        }

        availableSlots -= numberOfPeople;
        return true;
    }

    @Override
    public boolean cancel(int numberOfPeople) {
        if (numberOfPeople <= 0 ||
            availableSlots + numberOfPeople > capacity) {
            return false;
        }

        availableSlots += numberOfPeople;
        return true;
    }

    public void displaySchedule() {
        System.out.println("Time: " + timeSlot);
        System.out.println("Available Slots: "
                + availableSlots + "/" + capacity);
    }
}
