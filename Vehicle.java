class Vehicles {
    String brand;
    int speed;

    void displayInfor() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " Mile/Hr");
    }
}

class Cars extends Vehicles {
    int numberOfDoors;

    void displayCarInfo() {
        System.out.println("Doors: " + numberOfDoors);
    }
}

public class Vehicle {
    public static void main(String[] args) {
        Cars cars = new Cars();
        cars.brand = "DODGE HELL CAT";
        cars.speed =  170;
        cars.numberOfDoors = 2;

        cars.displayInfor();
        cars.displayCarInfo();
        

    }

}
