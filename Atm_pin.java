package Assignment2;
import java.util.*;

public class Atm_pin {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int pin = scan.nextInt();
		
		int crtPin = 123;
		
		while(pin!=crtPin) {
			System.out.println("wrong pin");
			pin = scan.nextInt();
		}
		System.out.println("Correct pin");
		
	}

}
