// Write a Java code for Hospital Staff Management System for Doctors, Nurses, and Technicians. 
// Model the common and role-specific staff details using an appropriate class hierarchy, constructors, and overridden performDuty() methods.

abstract class Hospital {
  String name;
  String id;
  String role;

  Hospital(String name, String id, String role) {
    this.name = name;
    this.id = id;
    this.role = role;
  }

  abstract void performDuty ();
}

class Doctor extends Hospital {
  Doctor (String name, String id) {
    super(name, id, "Doctor");
  }

  @Override
  void performDuty() {
    System.out.println("Doing Doctor's Duty.");
  }
}

class Nurse extends Hospital {
  Nurse (String name, String id) {
    super(name, id, "Nurse");
  }

  @Override 
  void performDuty () {
    System.out.println("Doing Nurse's Duty.");
  }
}

class Technician extends Hospital {
  Technician (String name, String id) {
    super(name, id, "Technician");
  }

  @Override 
  void performDuty () {
    System.out.println("Doing Technician's Duty.");
  }
}

public class Main {
  public static void main(String[] args) {
    Hospital doctor = new Doctor("Dr. Smith", "D101");
    Hospital nurse = new Nurse("Ms. Taylor", "N101");
    Hospital technician = new Technician("Mr. Subastian", "T101");

    doctor.performDuty();
    nurse.performDuty();
    technician.performDuty();
  }
}