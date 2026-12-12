package contracts;

public interface Reservable {
    boolean reserve(int numberOfPeople);
    boolean cancel(int numberOfPeople);
}
