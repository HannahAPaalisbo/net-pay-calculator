 import java.util.Scanner;
 
 public class NetPayCalculator {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        
        System.out.print("Enter Employee's Name: ");
        String EMP_NAME = input.nextLine();
        System.out.print("\nEnter Employee's Gross Pay: ");
        double gross_pay = input.nextDouble();
        
        System.out.println("-----------------------------------");
        
        System.out.println("Employee Name: " + EMP_NAME);
        System.out.println("Gross Pay: " + gross_pay);
        
        System.out.println("-----------------------------------");
        
        System.out.println("Deductions \t\t\t Amount");

 

        double deduction_w_tax = gross_pay * 0.23 ; //Witholding Tax: 23%
        double deduction_utang = gross_pay * 0.10; //Utang %: 10%
        
        System.out.println("Witholding Tax 23% \t\t" + deduction_w_tax);
        System.out.println("Utang 10%   \t\t\t" + deduction_utang);
        
        System.out.println("-----------------------------------");
        
        double net_pay = gross_pay - (deduction_w_tax + deduction_utang);
        
        System.out.println("Net Pay: \t\t\t" + net_pay);
        
        
        
    }
}