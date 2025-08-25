package ATM;

import java.util.Scanner;

public class ATMUserInterface {
    private static int status;
    public static void main(String[] args) throws Exception {
        AtmInterfaceImpl impl = new AtmInterfaceImpl();
        Scanner sc = new Scanner(System.in);
        int atmNum = 12345;
        int atmpin = 9999;
        System.out.println("WELCOME TO ATM MACHINE");
        System.out.println("ENTER THE ATM NUMBER");
        int atmNum2 = sc.nextInt();
        System.out.println("ENTER THE ATM PIN");
        int atmpin2 = sc.nextInt();
        if(atmNum == atmNum2 && atmpin == atmpin2){
            while(true){
                System.out.println(" 1.View Available Amount\n 2.Withdraw Amount\n 3.Deposit Amount\n 4.View Ministatement\n 5.Exit");
                System.out.println("Enter the choice");
                int choice = sc.nextInt();
                if(choice == 1){
                    impl.viewBalance();
                }
                else if(choice == 2){
                    System.out.println("Enter Amount to withdrawn");
                    Double withdrawAmount = sc.nextDouble();
                    impl.withdrawAmount(withdrawAmount);
                }
                else if(choice == 3){
                    System.out.println("Enter Amount to Deposit");
                    double depositAmount = sc.nextDouble();
                    impl.depositAmount(depositAmount);
                }
                else if(choice == 4){
                    impl.viewMiniStatement();
                }
                else if(choice == 5){
                    System.out.println("Collect your ATM Card\n Thank You for Choosing ATM Machine");
                    System.exit(status);
                }
                else{
                    System.out.println("Please enter correct choice");
                }
            }
            
        }
        else{
            System.out.println("INCORRECT ATM NUMBER OR PIN");
        }
        sc.close();
    }
}