// Explain how method overloading is achieved in object-oriented programming? 
// Explain with an example.

class SuperClass {
  public void superMethod () {
    System.out.println("I am an Method from Super Class.");
  }
}

class ChildClass extends SuperClass {
  @Override 
  public void superMethod () {
    System.out.println("I am an Method from Child Class.");
  }
}

public class Main {
  public static void main(String[] args) {
    SuperClass superClass1 = new SuperClass();
    superClass1.superMethod();

    SuperClass superClass2 = new ChildClass();
    superClass2.superMethod();
  }
}