package workshoppac;
import java.util.Scanner;

public class q7 {
		public static void main(String[] args) {
			Scanner user= new Scanner(System.in);
			System.out.println("Enter the celcius: ");
			double celcius = user.nextInt();
			double farhenite= (9/5) * celcius+32;
			System.out.print("the converted temperature is "+farhenite+ " F");
			}

	}

