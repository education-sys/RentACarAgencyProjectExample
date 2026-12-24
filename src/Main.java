import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Car mercedes001 = new Car(2025, true, true, true, true, 10, "mercedes");
        mercedes001.setMercedesRentPrice(80);

        Car audi001 = new Car(2025, false, true, true, true, 10, "audi");
        audi001.setAudiRentPrice(80);

        mercedes001.printCarInfoForCustomers();
        mercedes001.priceSet(5);
        mercedes001.setCarIsRented();
        mercedes001.printBill(5);
        mercedes001.setCarAvailable();
        mercedes001.setCarDirty();
        mercedes001.setCarWashed();
        mercedes001.setCarMiles(50);

        System.out.println(mercedes001);
        System.out.println(mercedes001.age);

        System.out.println("Neki kod koji sam dodavao nedelju dana");


    }

}
