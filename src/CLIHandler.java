import java.util.Scanner;

public class CLIHandler {
    private Scanner scanner;
    private BankSystem bankSystem;
    private User currentUser;
    private Account currentAccount;

    public CLIHandler() {
        scanner = new Scanner(System.in);
        bankSystem = new BankSystem();
    }

    public void run() {
        System.out.println(" Welcome to the Banking System!");
        while (true) {
            showMainMenu();
        }
    }

    private void showMainMenu() {
        System.out.println("\n_____ Main Menu _____");
        System.out.println("1. Sign Up");
        System.out.println("2. Log In");
        System.out.println("3. Exit");
        System.out.print(" Choose an option: ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                signUp();
                break;
            case "2":
                logIn();
                break;
            case "3":
                System.out.println(" Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println(" Invalid choice! Please select a valid option.");
        }
    }

    private void signUp() {
        System.out.print(" Enter a username: ");
        String username = scanner.nextLine();
        System.out.print(" Enter a password: ");
        String password = scanner.nextLine();

        if (bankSystem.signup(username, password)) {
            System.out.println(" Account created successfully! You can now log in :)");
        } else {
            System.out.println(" Error: That username is already taken. Try another one.");
        }
    }

    private void logIn() {
        System.out.print(" Enter username: ");
        String username = scanner.nextLine();
        System.out.print(" Enter password: ");
        String password = scanner.nextLine();

        if (bankSystem.login(username, password)) {
            currentUser = bankSystem.getCurrentUser();
            currentAccount = bankSystem.getAccount(currentUser.getAccountNumber());
            System.out.println(" Login successful! Welcome, " + currentUser.getUsername() + " :D");
            showUserMenu();
        } else {
            System.out.println(" Error: Invalid username or password.");
        }
    }

    private void showUserMenu() {
        while (true) {
            System.out.println("\n_____ Banking Menu _____");
            System.out.println("1. View Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Undo Last Transaction");
            System.out.println("7. Logout");
            System.out.print(" Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println(" Balance: " + currentAccount.getBalance());
                    break;
                case "2":
                    deposit();
                    break;
                case "3":
                    withdraw();
                    break;
                case "4":
                    transfer();
                    break;
                case "5":
                    viewTransactionHistory();
                    break;
                case "6":
                    undoTransaction();
                    break;
                case "7":
                    System.out.println(" Logged out successfully.");
                    currentUser = null;
                    currentAccount = null;
                    return;
                default:
                    System.out.println(" Invalid choice! Please select a valid option.");
            }
        }
    }

    private void deposit() {
        System.out.print(" Enter amount to deposit: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            if (bankSystem.deposit(currentAccount.getAccountNumber(), amount)) {
                System.out.println(" Deposited: " + amount);
            } else {
                System.out.println(" Deposit failed.");
            }
        } catch (NumberFormatException e) {
            System.out.println(" Error: Please enter a valid number.");
        }
    }

    private void withdraw() {
        System.out.print(" Enter amount to withdraw: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            if (bankSystem.withdraw(currentAccount.getAccountNumber(), amount)) {
                System.out.println(" Withdrawn: " + amount);
            } else {
                System.out.println(" Insufficient funds or withdraw failed.");
            }
        } catch (NumberFormatException e) {
            System.out.println(" Error: Please enter a valid number.");
        }
    }

    private void transfer() {
        System.out.print(" Enter recipient username: ");
        String recipientUsername = scanner.nextLine();
        System.out.print(" Enter amount to transfer: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            User recipientUser = bankSystem.getUserByUsername(recipientUsername);
            if (recipientUser != null) {
                if (bankSystem.transfer(currentAccount.getAccountNumber(), recipientUser.getAccountNumber(), amount)) {
                    System.out.println(" Transferred " + amount + " to " + recipientUsername);
                } else {
                    System.out.println(" Transfer failed.");
                }
            } else {
                System.out.println(" Error: Recipient not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println(" Error: Please enter a valid number.");
        }
    }

    private void viewTransactionHistory() {
        System.out.println("\n Transaction History:");
        for (Transaction txn : currentAccount.getTransactions()) {
            System.out.println(txn);
        }
    }

    private void undoTransaction() {
        if (currentAccount != null) {
            if (currentAccount.undoLastTransaction(bankSystem)) {
                System.out.println(" Last transaction undone successfully.");
            } else {
                System.out.println(" Undo failed or not possible.");
            }
        } else {
            System.out.println(" You must be logged in to undo a transaction.");
        }
    }
}