import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        Car car = new Car("TOYOTA", 2025, 4);
        car.printInfo();
        car.printNumberOfDoors();
        car.move();

        ElectricCar electricCar = new ElectricCar("TESLA", 2025);
        electricCar.printInfo();
        electricCar.chargeElectric();

        String[] fruits = {"apple", "orange", "pear"};

        for (String fruit : fruits){
            System.out.println(fruit);
        }
        // lambda functions
        Function<Integer, Integer> duplicate = lambda -> lambda * 2;
        System.out.println(duplicate.apply(5));

        // Streams
        List<String> words = Arrays.asList("java", "c#", "javascript", "python");

        words.stream()
                .filter(s -> s.startsWith("j"))
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
