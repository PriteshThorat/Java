// Apply Polymorphism and Data Encapsulation to design a real-world programming solution, illustrating their implementation and benefits.

class Super {
  void method () {
    System.out.println("I am an Super Class Method.");
  }
}

class Base extends Super {
  @Override 
  void method () {
    System.out.println("I am an Base Class Method.");
  }

  void method1 () {
    System.out.println("My name is Something.");
  }
  void method1 (String name) {
    System.out.println("My name is " + name + ".");
  }
}

public class Main {
  public static void main(String[] args) {
    Super super1 = new Super();
    super1.method();

    Super super2 = new Base();
    super2.method();

    Base base = new Base();
    base.method1();
    base.method1("Artist");
  }
}