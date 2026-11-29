// A college needs a simple system to store and display the basic details of a student such as name, roll number, and marks. 
// Develop a Java program using two classes, Student and Main, to create a student object and display its details. Use parameterized constructor to initialize the values to the objects and display at least three students' data.

class Student {
  String name;
  String rollNo;
  String marks;

  Student (String name, String rollNo, String marks) {
    this.name = name;
    this.rollNo = rollNo;
    this.marks = marks;
  }

  void display () {
    System.out.println("Student Name: " + name);
    System.out.println("Student Roll No: " + rollNo);
    System.out.println("Student Marks: " + marks + "\n");
  }
}

public class Main {
  public static void main (String[] args) {
    Student student1 = new Student("Pritesh Thorat", "101", "90");
    Student student2 = new Student("Vivek Thombare", "102", "80");
    Student student3 = new Student("Samarth Rokade", "103", "95");

    student1.display();
    student2.display();
    student3.display();
  }
}