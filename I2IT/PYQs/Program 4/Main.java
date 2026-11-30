// Write a Java program to copy the content of the file "file1.txt" into a new file "file2.txt".   

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try {
      File file = new File("file1.txt");
      FileWriter fileWriter = new FileWriter("file2.txt", true);
      Scanner sc = new Scanner(file);

      while (sc.hasNextLine()) {
        fileWriter.append("\n" + sc.nextLine());
      }

      sc.close();
      fileWriter.close();
    } catch (Exception e) {
      System.out.println(e);
    }
  }
}
