package workshoppac;

import java.util.Scanner;

public class q8 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the radius");
	int radius= sc.nextInt();
	System.out.println("enter the height");
	int height= sc.nextInt();
	double volume = 3.143* (radius*radius)*height;
	System.out.print("the volume is "+ volume);
	}
}
	
	