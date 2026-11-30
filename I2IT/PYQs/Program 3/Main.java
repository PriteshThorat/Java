// Write a program to handle primitive data types in file handling.

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try {
      FileWriter fileWriter = new FileWriter("myFile.txt");
      int i = 10;
      float f = 10.1f;
      double d = 10.1d;
      char c = 'c';

      fileWriter.write(Integer.toString(i) + " \n");
      fileWriter.append(Float.toString(f) + "\n");
      fileWriter.append(Double.toString(d) + "\n");
      fileWriter.append(c);

      fileWriter.close();

      File file = new File("myFile.txt");
      Scanner sc = new Scanner(file);

      while (sc.hasNextLine()) {
        System.out.println(sc.nextLine());
      }

      sc.close();
    } catch (Exception e) {
      System.out.println(e);
    }
  }
}
