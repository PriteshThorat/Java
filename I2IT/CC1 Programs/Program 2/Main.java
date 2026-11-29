// Write a Java program that implements object interaction by passing an object as a parameter to a method.

class Complex {
  float real, img;

  Complex () {
    this.real = 0;
    this.img = 0;
  }
  Complex (float real, float img) {
    this.real = real;
    this.img = img;
  }
  
  void add (Complex c1, Complex c2) {
    float realSum = c1.real + c2.real;
    float imgSum = c1.img + c2.img;

    System.out.println("The Sum of Two Complex Number is " + realSum + " + " + imgSum + "i");
  }
}

public class Main {
  public static void main(String[] args) {
    Complex complex = new Complex();

    Complex obj1 = new Complex(5, 5);
    Complex obj2 = new Complex(10, 10);

    complex.add(obj1, obj2);
  }
}