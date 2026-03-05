package workshoppac;

public class q16 {
	    public static void main(String[] args) {

	        boolean expr1 = (5 > 3);
	        boolean expr2 = (8 > 5);
	        boolean andone = expr1 && expr2;
	        System.out.println("(5 > 3) AND (8 > 5) = " + andone);

	        expr1 = (5 > 3);
	        expr2 = (2 > 5);
	        boolean ortwo = expr1 || expr2;
	        System.out.println("(5 > 3) OR (2 > 5) = " + ortwo);

	        boolean notthree = !(5 == 10);
	        System.out.println("NOT (5 == 10) = " + notthree);
	    }
	}

