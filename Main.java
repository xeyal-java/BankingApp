package homeWork;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);

        Account accounts[] = new Account[100];
        boolean running = true;
        Scanner scanner = new Scanner(System.in);

        while(running) {
            System.out.println("Menu:");
            System.out.println("1. Create account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Run special action");
            System.out.println("5. Show account info");
            System.out.println("0. Exit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> createAccount(accounts, scanner);
                case 2 -> depositToAccount(accounts, scanner);
                case 3 -> withdrawFromAccount(accounts, scanner);
                case 4 -> runSpecialAction(accounts, scanner);
                case 5 -> showAccountInfo(accounts, scanner);
                case 0 -> {
                    running = false;
                    System.out.println("Exiting...");
                }
                default -> System.out.println("Invalid option!");
            }
        }

    }


    public static void createAccount(Account[] accounts, Scanner scanner) {
        System.out.print("Enter account number: ");
        String accNum = scanner.next();

        System.out.print("Enter owner name: ");
        String owner = scanner.next();

        System.out.print("Enter starting balance: ");
        double balance = scanner.nextDouble();

        System.out.println("Select type:");
        System.out.println("1 Loan Account");
        System.out.println("2 Deposit Account");
        System.out.println("3 Mortgage Account");



        int type = scanner.nextInt();

        Account newAccount = switch (type) {
            case 1 -> new LoanAccount(accNum, owner, balance);
            case 2 -> new DepositAccount(accNum, owner, balance);
            case 3 -> new MortgageAccount(accNum, owner, balance);
            default -> {
                System.out.println("Invalid type!");
                yield null;
            }
        };

        if (newAccount == null) {
            return;
        }


        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i] == null) {
                accounts[i] = newAccount;
                System.out.println("Account created!");
                return;
            }
        }
        System.out.println("Account list is full!");
    }

    public static void depositToAccount(Account[] accounts, Scanner scanner) {
        System.out.print("Enter account number: ");
        String num = scanner.next();

        Account acc = findAccount(accounts, num);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();

        acc.depositAccount(amount);
        System.out.println("Deposit successful!");
    }

    public static void withdrawFromAccount(Account[] accounts, Scanner scanner) {
        System.out.print("Enter account number: ");
        String num = scanner.next();

        Account acc = findAccount(accounts, num);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        acc.withdrawAccount(amount);
    }

    public static void runSpecialAction(Account[] accounts, Scanner scanner) {
        System.out.print("Enter account number: ");
        String num = scanner.next();

        Account acc = findAccount(accounts, num);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        if (acc instanceof LoanAccount) {
            ((LoanAccount) acc).chargeInterest();
            System.out.println("Interest charged.");
        }
        else if (acc instanceof DepositAccount) {
            ((DepositAccount) acc).addMonthlyBonus();
            System.out.println("Bonus added.");
        }
        else if (acc instanceof MortgageAccount) {
            ((MortgageAccount) acc).addMonthlyFee();
            System.out.println("Monthly fee applied.");
        }
    }

    public static void showAccountInfo(Account[] accounts, Scanner scanner) {
        System.out.print("Enter account number: ");
        String num = scanner.next();

        Account acc = findAccount(accounts, num);

        if (acc == null) {
            System.out.println("Account not found!");
        } else {
            System.out.println(acc);
        }
    }

    public static Account findAccount(Account[] accounts, String number) {
        for (Account acc : accounts) {
            if (acc != null && acc.getAccountNumber().equals(number)) {
                return acc;
            }
        }
        return null;
    }
}



