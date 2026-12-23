package aiml;
import java.util.Scanner;
public class prana {

	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int res=a/b;
			System.out.println(res);
		}
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
	}
	}
	
