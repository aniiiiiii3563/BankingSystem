// A simple demonstration of banking system in java -->
/**
 * @author (Aniruddha Roy)
 * @version (v2.2)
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

            int ch;
            try {
                ch = sc.nextInt();
            } catch(Exception e) {
                sc.nextLine();          // throw away the wrong input
                System.out.println("Please enter a number from 1 to 5.");
                continue;
            }

            switch(ch) {
                case 1:
                    showBalance(balance);
                    break;

                case 2:
                    balance += deposit();
                    break;

                case 3:
                    balance -= withdraw(balance);
                    break;

                case 4:
                    showHistory();
                    break;

                case 5:
                    isRunning = false;
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        System.out.println("**************************************");
        System.out.println("    Thank You for banking with us!    ");
        System.out.println("**************************************");
    }

    //Balance
    static void showBalance(double balance) {
        System.out.printf("Current Balance: Rs.%.2f%n", balance);
    }

    //Deposit
    static double deposit() {
        System.out.print("Enter an amount to be deposited: Rs.");

        double amount;
        try {
            amount = sc.nextDouble();
        } catch(Exception e) {
            sc.nextLine();
            System.out.println("Please enter a valid amount!");
            return 0;
        }

        // this one check covers zero, negative numbers and NaN
        if(!(amount > 0)) {
            System.out.println("Amount must be more than zero!");
            return 0;
        }

        System.out.printf("Rs.%.2f has been deposited successfully!%n", amount);

        dateTime.add(LocalDateTime.now());
        transactionType.add("Deposit");
        amounts.add(amount);

        return amount;
    }

    //Withdraw
    static double withdraw(double balance) {
        System.out.print("Enter an amount to be withdrawn: Rs.");

        double amount;
        try {
            amount = sc.nextDouble();
        } catch(Exception e) {
            sc.nextLine();
            System.out.println("Please enter a valid amount!");
            return 0;
        }

        if(!(amount > 0)) {
            System.out.println("Amount must be more than zero!");
            return 0;
        }

        if(amount > balance) {
            System.out.println("Insufficient Balance!");
            return 0;
        }

        System.out.printf("Rs.%.2f has been withdrawn successfully!%n", amount);

        dateTime.add(LocalDateTime.now());
        transactionType.add("Withdraw");
        amounts.add(amount);

        return amount;
    }

    //Transaction History
    static void showHistory() {
        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("************************** TRANSACTION HISTORY **************************");

        if(dateTime.size() == 0) {
            System.out.println("No transactions available!");
        } else {
            System.out.printf("%-15s %-20s %-20s %s%n",
                "Transaction ID", "Date & Time", "Transaction Type", "Amount");

            for(int i = 0; i < dateTime.size(); i++) {
                System.out.printf("%-15d %-20s %-20s Rs.%.2f%n",
                    i + 1,
                    dateTime.get(i).format(formatter),
                    transactionType.get(i),
                    amounts.get(i));
            }
        }

        System.out.println("*************************************************************************");
    }
}
