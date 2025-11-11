package progects.java;
import java.util.Scanner; 

public class Lab1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in, "UTF-8");

        double e = Math.exp(1);
        double x;
        double y;
        double d;
        double d1;
        double d2;
        double dd;

        System.out.print("Введите число x: ");
        x = scanner.nextDouble();

        System.out.print("Введите число y: ");
        y = scanner.nextDouble();

        d = (x * Math.pow(e, x * y) + 8 * Math.pow(Math.sin(x), 2))/(x*(x-y)*(3*x+y));
        d1 = x * Math.pow(e, x * y) + 8 * Math.pow(Math.sin(x), 2);
        d2 = x*(x-y)*(3*x+y);
        dd = d1 / d2;

        System.out.println("d = " + d);
        System.out.println("dd = " + dd);
        
        scanner.close();
    }
}