// Implement a program for maintaining a database of student records using Files. 
// Student has Student_id, name, Roll_no, Class, marks, and address. 
// Display the data for a few students:   
// 1. Create Database
// 2. Display Database
// 3. Delete Records
// 4. Update Record
// 5. Search Record

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

class Student {
  static String fileName = "myData.csv";

  Student () throws Exception {
    FileWriter fileWriter = new FileWriter(fileName);

    fileWriter.write("Student ID, Name, Roll No, Class, Marks, Address");

    fileWriter.close();
  }

  void write (String id, String name, String rollNo, String studentClass, String marks, String address) throws Exception {
    FileWriter fileWriter = new FileWriter(fileName, true);

    fileWriter.append("\n" + id + ", " + name + ", " + rollNo + ", " + studentClass + ", " + marks + ", " + address);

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
  void search (String keyword) throws Exception {
    File file = new File(fileName);
    Scanner sc = new Scanner(file);
    boolean flag = false;

    System.out.println("Search Result: ");

    while (sc.hasNextLine()) {
      String line = sc.nextLine();
      if (line.contains(keyword)) {
        flag = true;

        System.out.println(line);
      }
    }

    if (!flag) 
      System.out.println("No Records Found");

    sc.close();
  }
  void delete (String id) throws Exception {
    File file = new File(fileName);
    Scanner sc = new Scanner(file);
    String updatedData = "";

    while (sc.hasNextLine()) {
      String line = sc.nextLine();
      if (!line.contains(id)) {
        updatedData += "\n" + line;
      }
    }

    sc.close();

    FileWriter fileWriter = new FileWriter(fileName);
    fileWriter.write(updatedData);

    fileWriter.close();
  }
  void update (String id, String name, String rollNo, String studentClass, String marks, String address) throws Exception {
    File file = new File(fileName);
    Scanner sc = new Scanner(file);
    String updatedData = "";

    while (sc.hasNextLine()) {
      String line = sc.nextLine();
      if (!line.contains(id)) {
        updatedData += "\n" + line;
      } else {
        updatedData += "\n" + id + ", " + name + ", " + rollNo + ", " + studentClass + ", " + marks + ", " + address;
      }
    }

    sc.close();

    FileWriter fileWriter = new FileWriter(fileName);
    fileWriter.write(updatedData);

    fileWriter.close();
  }
}

public class Main {
  public static void main(String[] args) {
    try {
      Student student = new Student();

      student.write("S101", "Pritesh", "R101", "A", "90", "Some");
      student.write("S102", "Pritesh", "R102", "A", "90", "Some");
      student.write("S103", "Pritesh", "R103", "A", "90", "Some");
      student.write("S104", "Pritesh", "R104", "A", "90", "Some");
      student.write("S105", "Pritesh", "R105", "A", "90", "Some");

      student.read();

      // student.search("S105");

      // student.update("S105", "Pandit", "R105", "A", "90", "Some");

      student.delete("104");

      student.read();
    } catch (Exception e) {
      System.out.println(e);
    }
  }
}