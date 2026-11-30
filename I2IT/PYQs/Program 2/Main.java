// Explain the following File operations using File class:   
// 1. Create a File
// 2. Read from a File
// 3. Write to a File
// 4. Close a File

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try {
      FileWriter fileWriter = new FileWriter("myFile.txt");
      String text = "This is Some Text.";
      fileWriter.write(text);

      fileWriter.close();

      File file = new File("myFile.txt");
      Scanner sc = new Scanner(file);
      System.out.println(sc.nextLine());

      sc.close();
    } catch (Exception e) {
      System.out.println(e);
    }
  }
}