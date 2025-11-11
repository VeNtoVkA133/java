package progects.java;
import java.util.Scanner; 

public class Lab3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in, "UTF-8");

        double y = 3;

		for (double x = -3; x <= 3; x += 0.25) {
			if (x > 2) {
				y = Math.exp(x);
			}
			else if (x >= -2 && x <= 2) {
				y = x + 4;
			}
			else {
				y = 0;
			}
		}

    	    System.out.println("y = " + y);
	
    	    scanner.close();
    	}
}