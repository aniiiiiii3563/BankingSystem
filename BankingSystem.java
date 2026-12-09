// A simple demonstration of banking system in java -->
/** 
  * By Aniruddha Roy
  * https://github.com/aniiiiiii3563
  */
import java.util.Scanner;

public class BankingSystem {
    static Scanner sc = new Scanner(System.in);
    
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
           System.out.println("4. Exit");
           System.out.println("**************");
        
           System.out.print("Enter your choice(1-4): ");
           ch=sc.nextInt();
        
           switch(ch) {
            case 1: showBalance(balance);
            break;
            case 2: balance += deposit();
            break;
            case 3: balance -= withdraw(balance);
            break;
            case 4: isRunning = false;
            break;
            default: System.out.println("Invalid Choice!");
           }
        }
        
        System.out.println("*************************************");
        System.out.println("Thank You for using! Have a nice day!");
        System.out.println("*************************************");
        
        sc.close();
    }
    
    static void showBalance(double balance) {
        System.out.println("**************");
        System.out.printf("Balance: ₹%.2f\n", balance);
    }
    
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
            System.out.printf("₹%.2f has been deposited successfully!\n", amount);
            return amount;
        }
    }
    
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
            System.out.printf("₹%.2f has been withdrawn successfully!\n", amount);
            return amount;
        }
    }
}
