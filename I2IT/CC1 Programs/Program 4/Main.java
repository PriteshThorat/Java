// Write a Java program by applying different access modifiers to class members. 
// Demonstrate their scope and justify the choice of access modifiers.

class MyClass {
  void defaultMethod () {
    System.out.println("This is an Default Method.");
  }
  public void publicMethod () {
    System.out.println("This is an Public Method.");
  }
  protected void protectedMethod () {
    System.out.println("This is an Protected Method.");

    privateMethod();
  }
  private void privateMethod () {
    System.out.println("This is an Private Method which is called from protectedMethod().");
  }
}

public class Main {
  public static void main(String[] args) {
    MyClass myClass = new MyClass();

    myClass.defaultMethod();
    myClass.publicMethod();
    myClass.protectedMethod();
  }
}