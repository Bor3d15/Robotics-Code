public class Main {
    public static void main(String[] args) {
        // Section 1: default constructor
        BankAccount account1 = new BankAccount();
        System.out.println("--- Default Constructor Account ---"); 
        System.out.println("Account Holder: " + account1.getAccountHolder());
        System.out.println("Balance: $" + account1.getBalance()); 
        
        // Section 2: parameterized constructor
        BankAccount account2 = new BankAccount("Jace Carson", 324.25);
        System.out.println("\n --- Parameterized Constructor Account");
        System.out.println("Account Holder: " + account2.getAccountHolder());
        System.out.println("Balance: $" + account2.getBalance()); 

        // Section 3: testing 
        System.out.println("\n--- Testing setBalance() ---");

        // Valid value 
        System.out.println("Updating " + account2.getAccountHolder() + "'s balance to $560.0...");
        account2.setBalance(560.0);
        System.out.println("Updated Balance: $" + account2.getBalance());
        // Invalid value
        System.out.println("\nAttempting to set " + account2.getAccountHolder() + "'s balance to -$30.0...");
        account2.setBalance(-30.0);
        System.out.println("Current Balance: $" + account2.getBalance());
    }
}
