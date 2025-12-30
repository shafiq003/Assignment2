package Assignment2;
import java.util.*;

public class Pass_val {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String pass = scan.nextLine();
		
		while(pass.length()<8) {
			System.out.println("password is too short");
			pass = scan.nextLine();
		}
		System.out.println("strong password");

	}

}
