package workshoppac;
import java.util.Scanner;

public class q14 {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter amount in USD: ");
	        double usd = sc.nextDouble();

	        System.out.print("Enter exchange rate: ");
	        double rate = sc.nextDouble();

	        double convert = usd * rate;

	        System.out.println("Converted amount: " + convert);

	       
	    }
	}


