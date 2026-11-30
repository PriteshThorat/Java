// How do you write to a file and read from a file using FileWriter and FileReader class, respectively?

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class Main {
  public static void main (String[] args) {
    try {
      FileWriter fileWriter = new FileWriter("myFile.txt");
      String text = "This is an Some Text";

      fileWriter.write(text);

      fileWriter.close();

      FileReader fileReader = new FileReader("myFile.txt");
      Scanner sc = new Scanner(fileReader);

      System.out.println(sc.nextLine());

      fileReader.close();
      sc.close();
    } catch (Exception e) {
      System.out.println(e);
    }
  }
}