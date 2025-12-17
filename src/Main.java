import java.util.Scanner;

public class Main {
    static double balance = 0;
    static void showBalance(double balance){
        System.out.println("*****************");
        System.out.printf("$%.2f \n",balance);
    }
    static void deposit(double amount){
       if(amount > 0) {
           balance += amount;
           System.out.printf("you have deposited $%.2f birr \n", amount);
       }    }
    static void withdraw(double amount){
        if(balance  >= amount){
            balance -= amount;
            System.out.printf("you have withdraw $%.2f birr \n", amount);
        }else{
            System.out.println("insufficient balance");
        }
    }






    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean is_Running = true;
        int choice;
        while (is_Running){
        System.out.println("*****************");
        System.out.println(" BANKING PROGRAM ");
        System.out.println("******************");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("******************");

        System.out.print("Enter your choice (1-4)");


            choice = scanner.nextInt();
            double amount;
            switch (choice){
            case 1 :
                showBalance(balance);
                break;
            case 2 :
                System.out.print("Enter amount to deposit: ");
                amount = scanner.nextDouble();
                deposit(amount);
                break;
            case 3:
                System.out.print("Enter amount to withdraw: ");
                amount = scanner.nextDouble();
                withdraw(amount);
                break;
            case 4:
                System.out.println("Exit");
                is_Running = false;
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
        scanner.close();
    }


}
