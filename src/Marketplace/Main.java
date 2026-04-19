package Marketplace;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		Login Log = new Login();
		Register Reg = new Register();
		
		
		System.out.println("Welcome to, JaCoLe (Java Console)");
		System.out.print("Create an account or Log in?"
				+ "\n [1] Sign up"
				+ "\n [2] Sign in"
				+ "\n [3] Exit"
				+ "\n ->");
		int choice = input.nextInt();
		
		if (choice == 1) { 
		Reg.main(args);
		Log.main(args);
		}
		else if (choice == 2) {
		Log.main(args);
		}
		else if (choice == 3) {
		System.exit(0);	
		}
		else {
			System.err.println("An error occured. Please check your inputs");
		}
	}
}
