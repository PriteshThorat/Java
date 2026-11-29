// Evaluate whether a generic class is suitable for storing student information when the Student ID can be either an Integer or a String, while the student name and marks are always String and double. 
// Justify your choice and develop a Java program for the same. 
// Use exception handling to ensure that marks are between 0 and 100, and demonstrate the program with both integer and string Student IDs.

class Student<T> {
  T studentId;
  String studentName;
  double studentMarks;

  Student (T studentId, String studentName, double studentMarks) throws Exception {
    if (studentMarks < 0 || studentMarks > 100) {
      throw new Exception("Exception: Marks should be between 0 and 100.");
    }

    this.studentId = studentId;
    this.studentName = studentName;
    this.studentMarks = studentMarks;
  }

  void display () {
    System.out.println("Student Detail:-");
    System.out.println("Student ID: " + studentId);
    System.out.println("Student Name: " + studentName);
    System.out.println("Student Marks: " + studentMarks);
  }
}

public class Main {
  public static void main(String[] args) {
    try {
      Student<String> student1 = new Student<>("101", "Pritesh Thorat", 45);
      student1.display();

      Student<Integer> student2 = new Student<>(102, "Vivek Thombare", 60);
      student2.display();
    } catch (Exception e) {
      System.out.println(e);
    }
  }
}
