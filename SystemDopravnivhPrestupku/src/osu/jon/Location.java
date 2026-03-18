package osu.jon;

public class Location {
    public String locationName;
    public Car cars[];
    public Police policemen[];
    public Sign signs[];

    public Location(String locationName, Car[] cars, Police[] policemen, Sign[] signs) {
        this.locationName = locationName;
        this.cars = cars;
        this.policemen = policemen;
        this.signs = signs;
    }
}
