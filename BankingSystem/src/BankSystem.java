import java.util.HashMap;
import java.util.Scanner;

public class BankSystem {
    private static HashMap<String, Account> accounts = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Create Account\n2. Deposit\n3. Withdraw\n4. View Balance\n5. Exit");
            int choice = sc.nextInt();
            sc.nextLine(); // Clear input buffer

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter account number: ");
                        String accNum = sc.nextLine();
                        System.out.print("Account type (savings/current): ");
                        String type = sc.nextLine().toLowerCase();
                        if (type.equals("savings"))
                            accounts.put(accNum, new SavingsAccount(accNum));
                        else if (type.equals("current"))
                            accounts.put(accNum, new CurrentAccount(accNum));
                        else
                            throw new InvalidTransactionException("Invalid account type.");
                        System.out.println("Account created.");
                        break;

                    case 2:
                        System.out.print("Account number: ");
                        accNum = sc.nextLine();
                        System.out.print("Amount to deposit: ");
                        double depositAmt = sc.nextDouble();
                        Account acc = accounts.get(accNum);
                        if (acc == null) throw new InvalidTransactionException("Account does not exist.");
                        acc.deposit(depositAmt);
                        System.out.println("Deposit successful.");
                        break;

                    case 3:
                        System.out.print("Account number: ");
                        accNum = sc.nextLine();
                        System.out.print("Amount to withdraw: ");
                        double withdrawAmt = sc.nextDouble();
                        acc = accounts.get(accNum);
                        if (acc == null) throw new InvalidTransactionException("Account does not exist.");
                        acc.withdraw(withdrawAmt);
                        System.out.println("Withdrawal successful.");
                        break;

                    case 4:
                        System.out.print("Account number: ");
                        accNum = sc.nextLine();
                        acc = accounts.get(accNum);
                        if (acc == null) throw new InvalidTransactionException("Account does not exist.");
                        System.out.println("Balance: " + acc.getBalance());
                        break;

                    case 5:
                        System.out.println("Goodbye!");
                        return;

                    default:
                        System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                LoggerUtil.logError(e.getMessage());
            }
        }
    }
}
