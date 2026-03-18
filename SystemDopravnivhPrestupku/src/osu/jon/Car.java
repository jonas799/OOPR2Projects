package osu.jon;

public class Car {
    private double speed;
    private boolean isParked;
    private String licencePlate;
    private Fine fines[];

    public Car(double speed, boolean isParked, String licencePlate, Fine[] fines) {
        this.speed = speed;
        this.isParked = isParked;
        this.licencePlate = licencePlate;
        this.fines = fines;
    }
}
