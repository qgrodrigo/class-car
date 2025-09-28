public class Vehicle {
    private String brand;
    private int year;

    // constructor
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // getters and setters

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // define method to print vehicle information
    public void printInfo(){
        System.out.println("Brand: " + brand + " Year: " + year);
    }

    // define method to move the vehicle
    public void move(){
        System.out.println("The vehicle is moving");
    }
}
