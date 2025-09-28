import java.sql.SQLOutput;

public class ElectricCar extends Vehicle implements Electric{
    public ElectricCar(String brand, int year) {
        super(brand, year);
    }
    @Override
    public void chargeElectric() {
        System.out.println("Charge electric car...");
    }
}
