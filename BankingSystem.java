
// A simple demonstration of banking system in java -->
/**
 * @author (Aniruddha Roy)
 * @version (v2.1)
 * https://github.com/aniiiiiii3563
 */

import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BankingSystem {
    static Scanner sc = new Scanner(System.in);

    static ArrayList<LocalDateTime> dateTime = new ArrayList<>();
    static ArrayList<String> transactionType = new ArrayList<>();
    static ArrayList<Double> amounts = new ArrayList<>();

    public static void main(String[] args) {
        int ch;
        double balance = 0.0;
        boolean isRunning = true;

        while(isRunning) {
            System.out.println("**************");
            System.out.println("BANKING SYSTEM");
            System.out.println("**************");
            System.out.println("1. Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.println("**************");

            System.out.print("Enter your choice(1-5): ");
            ch = sc.nextInt();

            switch(ch) {
                case 1:
                    System.out.print("Fetching account balance");
                    delayAnimation(2);
                    showBalance(balance);
                    break;

                case 2:
                    balance += deposit();
                    break;

                case 3:
                    balance -= withdraw(balance);
                    break;

                case 4:
                    System.out.print("Fetching transaction history");
                    delayAnimation(5);
                    transactionType();
                    break;

                case 5:
                    System.out.print("Closing your account session");
                    delayAnimation(4);
                    isRunning = false;
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        System.out.println("**************************************");
        System.out.println("    Thank You for banking with us!    ");
        System.out.println("**************************************");

        sc.close();
    }

    // Delay animation
    static void delayAnimation(int seconds) {
        for(int i = 0; i < seconds; i++) {
            try {
                Thread.sleep(1000);
                System.out.print(".");
            } catch(InterruptedException e) {
                System.out.println("Operation interrupted!");
            }
        }
        System.out.println("\n");
    }
    
    //Balance
    static void showBalance(double balance) {
        System.out.println("**************");
        System.out.printf("Current Balance: ₹%.2f%n", balance);
    }

    //Deposit
    static double deposit() {
        System.out.print("Enter an amount to be deposited: ₹");
        double amount = sc.nextDouble();

        if(amount < 0) {
            System.out.println("Amount can't be negative!");
            return 0;
        } else if(amount == 0.00) {
            System.out.println("Amount can't be zero!");
            return 0;
        } else {
            System.out.print("Processing deposit");
            delayAnimation(1);

            System.out.printf("₹%.2f has been deposited successfully!%n", amount);

            dateTime.add(LocalDateTime.now());
            transactionType.add("Deposit");
            amounts.add(amount);

            return amount;
        }
    }

    //Withdraw
    static double withdraw(double balance) {
        System.out.print("Enter an amount to be withdrawn: ₹");
        double amount = sc.nextDouble();

        if(amount > balance) {
            System.out.println("Insufficient Balance!");
            return 0;
        } else if(amount < 0) {
            System.out.println("Amount can't be negative!");
            return 0;
        } else if(amount == 0.00) {
            System.out.println("Amount can't be zero!");
            return 0;
        } else {
            System.out.print("Processing withdrawal");
            delayAnimation(1);

            System.out.printf("₹%.2f has been withdrawn successfully!%n", amount);

            dateTime.add(LocalDateTime.now());
            transactionType.add("Withdraw");
            amounts.add(amount);

            return amount;
        }
    }

    //Transaction History
    static void transactionType() {
        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        System.out.println("************************** TRANSACTION HISTORY **************************");

        if(dateTime.size() == 0) {
            System.out.println("No transactions available!");
        } else {
            System.out.printf("%-15s %-20s %-20s %s%n",
                "Transaction ID", "Date & Time", "Transaction Type", "Amount");

            for(int i = 0; i < dateTime.size(); i++) {
                System.out.printf("%-15d %-20s %-20s ₹%.2f%n",
                    i + 1,
                    dateTime.get(i).format(formatter),
                    transactionType.get(i),
                    amounts.get(i));
            }
        }

        System.out.println("*************************************************************************");
    }
}
