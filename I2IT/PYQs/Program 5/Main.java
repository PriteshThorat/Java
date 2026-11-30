// Design a Java program for employee management with the following operations:   
// 1. Create file
// 2. Write data into file
// 3. Read data from file   
// (Consider Name, employee id, and department as attributes of employee.)

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

class Employee {
  static String fileName = "myData.csv";
  Employee () throws Exception {
    FileWriter fileWriter = new FileWriter(fileName);

    fileWriter.write("Name, Employee ID, Department");

    fileWriter.close();
  }

  void write (String name, String id, String department) throws Exception {
    FileWriter fileWriter = new FileWriter(fileName, true);

    fileWriter.append("\n" + name + ", " + id + ", " + department);

    fileWriter.close();
  }

  void read () throws Exception {
    File file = new File(fileName);
    Scanner sc = new Scanner(file);

    while (sc.hasNextLine()) {
      System.out.println(sc.nextLine());
    }

    sc.close();
  }
}

public class Main {
  public static void main(String[] args) {
    try {
      Employee e = new Employee();

      e.write("Pritesh Thorat", "E101", "CE");
      e.write("Vivek Thombare", "E102", "CS");
      e.write("Soham Wanjare", "E103", "IT");

      e.read();
    } catch (Exception e) {
      System.out.println(e);
    }
  }
}
