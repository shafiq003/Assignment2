package Assignment2;
import java.util.*;

public class MobileNumCheck {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String num;
		
		do {
			System.out.println("Enter mobile number");
			num = scan.nextLine();
			
			if(num.length()<10) {
				System.out.println("Invalid mobile number");
			}
			
		}
		while(num.length()!=10);

	}

}
