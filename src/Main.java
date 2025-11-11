import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Welcome to Simple Banking System ===");

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Show All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 6) {
                System.out.println("Thank you for using our banking system!");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter account type (1-Savings, 2-Current): ");
                    int type = sc.nextInt();
                    sc.nextLine(); // clear buffer

                    System.out.print("Enter account number: ");
                    String accNum = sc.nextLine();

                    System.out.print("Enter holder name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter initial deposit: ");
                    double deposit = sc.nextDouble();

                    Account newAcc = (type == 1)? new SavingsAccount(accNum, name, deposit): new CurrentAccount(accNum, name, deposit);

                    bank.addAccount(newAcc);
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    String depAccNum = sc.next();
                    Account depAcc = bank.findAccount(depAccNum);
                    if (depAcc == null) {
                        System.out.println("Account not found!");
                        break;
                    }
                    System.out.print("Enter deposit amount: ");
                    depAcc.deposit(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    String wAccNum = sc.next();
                    Account wAcc = bank.findAccount(wAccNum);
                    if (wAcc == null) {
                        System.out.println("Account not found!");
                        break;
                    }
                    System.out.print("Enter withdraw amount: ");
                    try {
                        wAcc.withdraw(sc.nextDouble());
                    } catch (InsufficientFundsException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Enter account number: ");
                    String balAccNum = sc.next();
                    Account balAcc = bank.findAccount(balAccNum);
                    if (balAcc != null) {
                        balAcc.displayAccountInfo();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 5:
                    bank.showAllAccounts();
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
