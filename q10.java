package workshoppac;
import java.util.Scanner;

public class q10 {
		public static void main(String[] args) {
			int a,b;
			Scanner sc = new Scanner(System.in);
			System.out.println("enter a ");
			a = sc.nextInt();
			
			System.out.println("enter b ");
			b= sc.nextInt();

			int add = a+b;
			int diff = a-b;
			int mul = a*b;
			float div = a/b;
			System.out.println("addition is "+add);
			System.out.println("deiffrences is "+diff);
			System.out.println("multiply is "+mul);
			System.out.println("division is"+div);
		}
	}


