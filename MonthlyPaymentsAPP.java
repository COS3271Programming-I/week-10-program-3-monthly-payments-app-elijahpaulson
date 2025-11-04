package MonthlyPaymentsAPP;

import java.util.Scanner;

public class MonthlyPaymentsAPP {
	static Scanner userinput = new Scanner(System.in);
	// calculate the monthly payments in a function
	static double computePayment(double loanAmt,double rate,int numPeriods) {
    double interest = rate / 100.0;
    double partial1 = interest*Math.pow((interest+1), numPeriods);
    double denominator = (partial1/interest-1);
    double answer = Math.round(((loanAmt / denominator)*partial1)*100.0)/100.0;
    return answer;
 }

 public static void main (String[] args) {  
	 // get the user info
	 System.out.println("Welcome to Monthly Mortgage Calculator");
	 System.out.print ("\nEnter principle: ");
	 double a = userinput.nextDouble();
	 System.out.print ("Enter yearly interest rate (without %): ");
	 double b = userinput.nextDouble()/12;
	 System.out.print ("Enter number of years: ");
     int c = userinput.nextInt()*12;
     // display the result of the monthly payments
     System.out.println("\nThe monthly payment is $" + computePayment(a,b,c));
		}
  }
