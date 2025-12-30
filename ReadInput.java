package Assignment2;
import java.util.*;

public class ReadInput {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String val;
		
		do {
			System.out.println("Do you want to continue(y/n)");
			val = scan.nextLine();
		}
		while(val.equals("y")||val.equals("Y"));

	}

}
