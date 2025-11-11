package progects.java;
import java.util.Scanner; 

public class Lab2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in, "UTF-8");

        double x;
	    double a;
	    double b;
	    double f2 = 0;
	    double f;
	    String ff = null;
	    String fs;

        System.out.print("Введите число x: ");
        x = scanner.nextDouble();

        System.out.print("Введите число a: ");
        a = scanner.nextDouble();

        System.out.print("Введите число b: ");
        b = scanner.nextDouble();

        if (x > 0 && x <= 1) {
		    String f1 = "0 < x <= 1 | f = miel = ";
		    double miel = (x - a) / (x);
		    if (miel > (Math.sqrt(a)+x) || miel > Math.sin(x)) {
		    	miel = (Math.sqrt(a)+x);
		    	if (miel > Math.sin(x)) {
		    		miel = Math.sin(x);
		    	}
		    }
		    f2 = miel;
		    ff = f1;
	    }
	    else if (x > 1) {
	    	String f1 = "x > 1 | f = mael = ";
	    	double mael = Math.sqrt(x);
	    	if (mael < a * x) {
	    		mael = a * x;
	    	}
	    	f2 = mael;
	    	ff = f1;
	    }
	    else if (x <= 0) {
	    	String f1 = "x <= 0 | f = ax + b = ";
	    	double el = a * x + b;
	    	f2 = el;
	    	ff = f1;
	    }

        System.out.println("f = " + ff + f2);
        
        scanner.close();
    }
}