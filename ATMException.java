import java.util.Scanner;

public class ATMException{
     public static void main (String [] args){
         Scanner sc = new Scanner(System.in);
         int balance = 50000;
         try{
            System.out.println("Enter the  Withdrawl Amount:");
            int amount = sc.nextInt();
            if (amount > balance){
                throw new ArithmeticException("Insufficient Balance");
            }
balance = balance - amount;
System.out.println("Balance amount :"+balance);
         }
         catch(ArithmeticException e){
            System.out.println(e.getMessage());
         }
         finally{
            System.out.println("Thank you for Visiting US !");
         }
     }
}