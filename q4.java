package workshoppac;

import java.util.Scanner;

public class q4 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter the side a:");
		int a = sc.nextInt();
		System.out.print("Enter the side b:");
		int b = sc.nextInt();
		System.out.print("Enter the side c:");
		int c = sc.nextInt();
		double s = (a+b+c)/2;
		double area=Math.sqrt(s*(s-a)*(s-b)*(s-c));
		System.out.print(area);
		}

}
