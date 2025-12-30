package Assignment2;
import java.util.*;

public class MenuProgram {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int choice;
		int a,b;
		
		do {
			System.out.println("Add");
			System.out.println("Sub");
			System.out.println("Exit");
			choice = scan.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("enter two values");
				a = scan.nextInt();
				b = scan.nextInt();
				System.out.println("Addition: "+(a+b));
				break;
				
			case 2:
				System.out.println("enter two values");
				a = scan.nextInt();
				b = scan.nextInt();
				System.out.println("Subtract: "+(a-b));
				break;
				
			case 3:
				System.out.println("Exit program");
				break;
				
			default:
				System.out.println("Invalid");
				
			}
			
		}
		while(choice!=3);

	}

}
