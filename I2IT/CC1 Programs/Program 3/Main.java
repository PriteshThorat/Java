// Design a real-world 'Vehicle' system using the object-oriented paradigm, identifying and representing appropriate classes, objects, properties, and behaviors to address the given problem.

class Vehicle {
  void drive () {
    System.out.println("Someone is Driving an Vehicle");
  }
}

class Car extends Vehicle {
  @Override 
  void drive () {
    System.out.println("Someone is Driving a Car");
  }
}

class Bike extends Vehicle {
  @Override 
  void drive () {
    System.out.println("Someone is Driving a Bike");
  }
}

public class Main {
  public static void main(String[] args) {
    Vehicle vehicle = new Vehicle();
    vehicle.drive();
    
    Vehicle vehicle1 = new Car();
    vehicle1.drive();

    Vehicle vehicle2 = new Bike();
    vehicle2.drive();
  }
}