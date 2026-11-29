// Write a Java program for an ATM withdrawal system that accepts account balance and withdrawal amount from the user. 
// Handle invalid input using try-catch, create and use a user-defined InsufficientFundsException with throw and throws, and use finally to display a transaction completion message.

class InsufficientFundsException extends Exception {
  InsufficientFundsException () {
    super ("Insufficient Funds Exception");
  }
}

class ATM {
  int balance = 0;

  void addBalance (int balance) {
    this.balance += balance;

    System.out.println(balance + "Rs. of Balance Added to Account.");
  }

  void withdrawal (int amount) throws Exception {
    if (amount > balance) {
      throw new InsufficientFundsException();
    }

    balance = balance - amount;
    System.out.println(amount + "Rs. is withdrawal from Bank. And " + balance + "Rs. is your Balance.");
  }
}

public class Main {
  public static void main(String[] args) {
    ATM atm = new ATM();

    try {
      atm.addBalance(5000);

      atm.withdrawal(4000);
    } catch (Exception e) {
      System.out.println(e);
    } finally {
      System.out.println("Transaction Completed.");
    }
  }
}