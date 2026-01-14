import java.security.spec.RSAOtherPrimeInfo;

public class Car {

    public int age;

    public boolean automatic;

    public boolean isWashed;

    public boolean isRented;

    public boolean isOkState;

    public String brand;

    public int milesNumber;

    public double potrosnjaGoriva;

    public int mercedesPrice;

    public int seatPrice;

    public Car(int ageWeSet, boolean automatic, boolean isWashed, boolean isRented,boolean isOkState, String brand, int milesNumber, double potrosnjaGoriva) {
        this.age = ageWeSet;
        this.automatic = automatic;
        this.isWashed = isWashed;
        this.isRented = isRented;
        this.isOkState = isOkState;
        this.brand = brand;
        this.milesNumber = milesNumber;
        this.potrosnjaGoriva = potrosnjaGoriva;
    }

    public void setAge(int ageWeWannaSet) {
        this.age = ageWeWannaSet;
    }

    public int getAgeOfCar() {
        return this.age;

    }

    public void setAutomatic(boolean automaticYesOrNot) {
        this.automatic = automaticYesOrNot;
    }

    public boolean getAutomatic() {
        return this.automatic;
    }

    public void setBrand(String brandWeSet) {
        if (brandWeSet.equals("mercedes") || brandWeSet.equals("seat")) {
            this.brand = brandWeSet;
        }else {
            System.out.println("Uneli ste pogresan brend automobila");
        }
    }

    public String getBrand() {
        return this.brand;
    }

    public void isCarReadyForRent() {
        if (this.isRented == true && this.isOkState == true && this.isWashed == true) {
            System.out.println("Car is ready for renting");
        }else {
            System.out.println("Car is not ready for renting");
        }
    }

    public int priceSet(int numberofDays) {
        if (this.brand.equals("mercedes")) {
            return numberofDays * this.mercedesPrice;
        }else {
            return numberofDays * this.seatPrice;
        }

    }

    public void carInformations() {
        System.out.println("Age of car is: " + this.age);
        System.out.println("Brand of car is: " + this.brand);
        System.out.println("Car is automatic: " + this.automatic);
        System.out.println("Caris washed: " + this.isWashed);
        System.out.println("Car is ready for renting: " + this.isRented);
        System.out.println("Car is ok state: " + this.isOkState);
        System.out.println("Cars miles number is: " + this.milesNumber);

    }














}
