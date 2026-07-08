import java.util.Scanner;
public class ScanException{
    
    public static void main (String [] args ){

        Scanner sc = new Scanner(System.in);

        try{
             System.out.print("Enter Number :");
             String Value = sc.nextLine();
             int num = Integer.parseInt(Value);
             System.out.print("Number : " + num);

        }
    }
}



    
