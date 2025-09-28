public class Car extends Vehicle{
    private int numberOfDoors;

    public Car(String brand, int year, int numberOfDoors) {
        super(brand, year);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void move() {
        System.out.println("The car is moving");
    }

    // define method to print number of doors
    public void printNumberOfDoors(){
        System.out.println("Doors: " + numberOfDoors);
    }
}
