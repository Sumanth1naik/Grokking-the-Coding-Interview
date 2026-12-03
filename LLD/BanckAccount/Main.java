/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("-----------------------------");
  BankAccount obj = new BankAccount("ACC-123", "John Doe");
  boolean param_1 = obj.deposit(100);
  boolean param_2 = obj.withdraw(500);
  double param_3 = obj.getBalance();
  String param_4 = obj.getSummary();
  System.out.println(param_4);
    }
}