package progects.java;
import java.util.Scanner; 

public class Lab4 {
    
    public static void main(String[] args){
        
        Scanner scanner = new Scanner(System.in, "UTF-8");

        double Sigma1;
        double Teta1;
        double Sigma2;
        double Teta2;
        double r;
        System.out.print("Введите Sigma1...");
        Sigma1 = scanner.nextDouble();
        System.out.print("Введите Teta1...");
        Teta1 = scanner.nextDouble();
        System.out.print("Введите Sigma2...");
        Sigma2 = scanner.nextDouble();
        System.out.print("Введите Teta2...");
        Teta2 = scanner.nextDouble();
        System.out.print("Введите r...");
        r = scanner.nextDouble();
        
        double xa = kordx(Sigma1, Teta1, r);
        double ya = kordy(Sigma1, Teta1, r);
        double za = kordz(Sigma1, Teta1, r);
        
        double xb = kordx(Sigma2, Teta2, r);
        double yb = kordy(Sigma2, Teta2, r);
        double zb = kordz(Sigma2, Teta2, r);
        
        double R = Math.sqrt(Math.pow((xb - xa), 2) + Math.pow((yb - ya), 2) + Math.pow((zb - za), 2));
        
        System.out.println(R);
        scanner.close();
        }
        
        static double kordx(double sigma, double teta, double r)
        {
        	double x;
        
        	if (sigma < -3.14159265359)
        	{
        		sigma = 0;
        	}
        	else if (sigma > 3.14159265359)
        	{
        		sigma = 0;
        	}
        
        	if (Math.abs(teta) > 3.14159265359) {
        		teta = 0;
        	}
        	else {
        		teta = Math.abs(teta);
        	}
        
        	x = Math.abs(r) * Math.sin(teta) * Math.cos(sigma);
        	return x;
        }
        static double kordy(double sigma, double teta, double r)
        {
        	double y;
        
        	if (sigma < -3.14159265359)
        	{
        		sigma = 0;
        	}
        	else if (sigma > 3.14159265359)
        	{
        		sigma = 0;
        	}
        
        	if (Math.abs(teta) > 3.14159265359) {
        		teta = 0;
        	}
        	else {
        		teta = Math.abs(teta);
        	}
        
        	y = Math.abs(r) * Math.sin(teta) * Math.sin(sigma);
        
        	return y;
        }
        
        static double kordz(double sigma, double teta, double r)
        {
        	double z;
        
        	if (sigma < -3.14159265359)
        	{
        		sigma = 0;
        	}
        	else if (sigma > 3.14159265359)
        	{
        		sigma = 0;
        	}
        
        	if (Math.abs(teta) > 3.14159265359) {
        		teta = 0;
        	}
        	else {
        		teta = Math.abs(teta);
        	}
        
        	z = Math.abs(r) * Math.cos(teta);
        
        	return z;
        }
}
