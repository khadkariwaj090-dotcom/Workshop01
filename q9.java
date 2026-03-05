package workshoppac;
import java.util.Scanner;

public class q9 {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        double principal, rate, time, interest;
	        System.out.print("Enter the principal amount: ");
	        principal = sc.nextDouble();
	        System.out.print("Enter the rate of interest: ");
	        rate = sc.nextDouble();
	        System.out.print("Enter the time period: ");
	        time = sc.nextDouble();
	      interest = (principal * rate * time) / 100;
	        System.out.println("The simple interest is: " + interest);

	       
	    }
	}


