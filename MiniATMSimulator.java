// // import java.util.Scanner;
// // public class MiniATMSimulator{
// // public static void main(String Args[])
// // {
// // Scanner sc = new Scanner(System.in);
// // int pin = 7088;
// // double balance = 25000;
// // System.out.print("Enter your ATM PIN: ");
// // int EnterdPin = sc.nextInt();

// // if(EnterdPin != pin)
// // {
// // System.out.print("Invalid PIN");
// // }
// // while(true)
// // {
// // System.out.println("1. Check Balance");
// // System.out.println("2. Withdraw");
// // System.out.println("3. Deposite");
// // System.out.println("4. Exit");
// // int choice = sc.nextInt();
// // switch (choice) {
// // case 1:
// // 	System.out.println("Balance: "+ balance);
// // 	break;
// // case 2:
// // 	System.out.print("Enter amount: ");
// // 	double w = sc.nextDouble();
// // 	if (w <= balance) balance -= w;
// // 	else System.out.print("Insufficient balance");
// // 	break;
// // case 3:
// // 	System.out.print("Enter amount: ");
// // 	double d = sc.nextDouble();
// // 	break;
// // case 4:
// // 	System.exit(0);
// // }
// // }
// // }
// // }


// import java.util.Scanner;

// public class MiniATMSimulator {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         int pin = 7088;
//         int enteredPin;
//         int choice;
//         double balance = 10000;

//         System.out.print("Enter your ATM PIN: ");
//         enteredPin = sc.nextInt();

//         if (enteredPin != pin) {
//             System.out.println("❌ Invalid PIN. Access Denied!");
//             return;
//         }

//         System.out.println("✅ PIN Verified Successfully!");

//         while (true) {
//             System.out.println("\n------ ATM MENU ------");
//             System.out.println("1. Check Balance");
//             System.out.println("2. Withdraw Money");
//             System.out.println("3. Deposit Money");
//             System.out.println("4. Exit");
//             System.out.print("Enter your choice: ");

//             choice = sc.nextInt();

//             switch (choice) {
//                 case 1:
//                     System.out.println("💰 Available Balance: ₹" + balance);
//                     break;

//                 case 2:
//                     System.out.print("Enter amount to withdraw: ₹");
//                     double withdraw = sc.nextDouble();

//                     if (withdraw <= balance) {
//                         balance = balance - withdraw;
//                         System.out.println("✅ Please collect your cash.");
//                         System.out.println("Remaining Balance: ₹" + balance);
//                     } else {
//                         System.out.println("❌ Insufficient Balance!");
//                     }
//                     break;

//                 case 3:
//                     System.out.print("Enter amount to deposit: ₹");
//                     double deposit = sc.nextDouble();
//                     balance = balance + deposit;
//                     System.out.println("✅ Amount Deposited Successfully!");
//                     System.out.println("Updated Balance: ₹" + balance);
//                     break;

//                 case 4:
//                     System.out.println("🙏 Thank you for using ATM!");
//                     sc.close();
//                     System.exit(0);

//                 default:
//                     System.out.println("❌ Invalid Choice! Try Again.");
//             }
//         }
//     }
// }
import java.util.Scanner;

public class MiniATMSimulator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int pin = 1234;
        int enteredPin;
        int choice;
        double balance = 10000;

        System.out.print("Enter your ATM PIN: ");
        enteredPin = sc.nextInt();

        if (enteredPin != pin) {
            System.out.println("❌ Invalid PIN. Access Denied!");
            return;
        }


        System.out.println("✅ PIN Verified Successfully!");
    
        while (true) {
            System.out.println("\n------ ATM MENU ------");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("💰 Available Balance: ₹" + balance);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdraw = sc.nextDouble();

                    if (withdraw <= balance) {
                        balance = balance - withdraw;
                        System.out.println("✅ Please collect your cash.");
                        System.out.println("Remaining Balance: ₹" + balance);
                    } else {
                        System.out.println("❌ Insufficient Balance!");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to deposit: ₹");
                    double deposit = sc.nextDouble();
                    balance = balance + deposit;
                    System.out.println("✅ Amount Deposited Successfully!");
                    System.out.println("Updated Balance: ₹" + balance);
                    break;

                case 4:
                    System.out.println("🙏 Thank you for using ATM!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid Choice! Try Again.");
            }
        }
}
}


