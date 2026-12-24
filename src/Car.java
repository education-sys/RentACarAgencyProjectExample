public class Car {

    public int age;

    public boolean automatic;

    public boolean isWashed;

    public boolean isInGarage;

    public boolean isInOKstate;

    public int milesNumber;

    public String brand;

    public static String rentAcarCompanyName = "ABC Rent A car agency";

    public int mercedesPrice;

    public int audiPrice;

    public Car(int ageWeSet, boolean automaticYesNo, boolean isWashedCar, boolean isInGarage, boolean isOKstateCar, int milesNumberOfCar, String brandOfCar) {
        this.age = ageWeSet;
        this.automatic = automaticYesNo;
        this.isWashed = isWashedCar;
        this.isInGarage = isInGarage;
        this.isInOKstate = isOKstateCar;
        this.milesNumber = milesNumberOfCar;;
        this.brand = brandOfCar;
    }

    public Car(int ageWeSet, boolean automaticYesNo) {
        this.age = ageWeSet;
        this.automatic = automaticYesNo;
    }

    public Car(){

    }

    public void setAge(int ageWeSet) {
        this.age = ageWeSet;
    }

    public int getAge() {
        return this.age;
    }

    public void getBrand(){
        System.out.println("Brand of car is " + this.brand + ".");
    }

    public void setMercedesRentPrice(int mercedesPriceWeSet){
        this.mercedesPrice = mercedesPriceWeSet;
    }

    public void setAudiRentPrice (int audiPriceWeSet){
        this.audiPrice = audiPriceWeSet;
    }

    public void setBrand(String brandOfCar) {
        if (brandOfCar.equals("mercedes") || brandOfCar.equals("audi")) {
            this.brand = brandOfCar;
        } else {
            System.out.println("You entered invalid brand, please check your input");
        }
    }

    public void setIsItAutomatic(boolean isItAutomaticOrNot) {
        this.automatic = isItAutomaticOrNot;
    }

    public void setCarWashed() {
        this.isWashed = true;
    }

    public void setCarDirty() {
        this.isWashed = false;
    }

    public void setCarIsRented() {
        this.isInGarage = false;
    }

    public void setCarAvailable() {
        this.isInGarage = true;
    }

    public void carIsInWorkshop() {
        this.isInOKstate = false;
    }

    public void carIsInOKState() {
        this.isInOKstate = true;
    }

    public void setCarMiles(int numberOfMilesWeAdd) {
        this.milesNumber = this.milesNumber + numberOfMilesWeAdd ;
    }

    public void isCarReadyForRent(){
        if (this.isInGarage==true && this.isWashed==true && this.isInOKstate==true){
            System.out.println("Car is ready for renting.");
        }else {
            System.out.println("Car is not ready for renting.");
        }
    }

    public int priceSet(int numberOfDaysCarUsed){
        if (this.brand.equals("mercedes")){
            return numberOfDaysCarUsed * this.mercedesPrice;
        }else {
//            nema potrebe za == "audi" jer samo dve kombinacije su moguće
            return numberOfDaysCarUsed * this.audiPrice;
        }
    }

    public void priceInfo(){
        if (this.brand.equals("mercedes")){
            System.out.println("Price per day is " + this.mercedesPrice + ".");
        }else {
            System.out.println("Price per day is " + this.audiPrice + ".");
        }
    }

    public void printCarInfoForCustomers() {
        System.out.println("Brand of car is " + this.brand + ".");
        System.out.println("Age of car is " + this.age + ".");
        System.out.println("Car is automatic " + this.automatic + ".");
        System.out.println("Current mileage is " + this.milesNumber + ".");
        this.priceInfo();
    }

    public void printBill(int numberOfDaysCarRented){
        System.out.println("Your bill for car:");
        System.out.println("Brand of car is " + this.brand + ".");
        System.out.println("Age of car is " + this.age + ".");
        System.out.println("Car is automatic " + this.automatic + ".");
        System.out.println("Rent a car Shop name" + this.rentAcarCompanyName + ".");
        System.out.println("Price is " + priceSet(numberOfDaysCarRented) + ".");
    }

}



