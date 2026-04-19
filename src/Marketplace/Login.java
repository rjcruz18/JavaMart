package Marketplace;
import static java.nio.file.AccessMode.EXECUTE;
import static java.nio.file.AccessMode.READ;
import static java.nio.file.AccessMode.WRITE;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.Scanner;

public class Login {
	public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	
	Register reg = new Register();
	try {
	java.nio.file.FileSystem fs =  FileSystems.getDefault();
	Path filePath = fs.getPath("C:\\Users\\jcbca\\Desktop\\Reb\\Java\\src\\Accounts.txt");
	filePath.getFileSystem().provider().checkAccess(filePath, READ, WRITE, EXECUTE);
	
	Scanner FileReader = new Scanner(filePath);
	System.out.println("Please enter your login credentials.");
	System.out.print("Enter your name: ");
	String name = input.nextLine();
	System.out.println("!!NOTE: DO NOT SHOW YOUR PASSWORD TO SOMEONE ELSE!!");
	System.out.print("Enter your password: ");
	String password = input.nextLine();
	
	boolean isLogInSuccess = false;
	while(FileReader.hasNext()) {
	String account = FileReader.nextLine();
	if (account.equals(name + ":" + password)) 
	{
		isLogInSuccess = true;
		break;
	} else {
		isLogInSuccess = false;
			}
		}
	if (isLogInSuccess) 
	{
		System.out.println("Login Sucess!");
	} 
	else 
	{
		System.out.println("Login Failed. Account not found.");
		System.out.println("Want to create an account?"
				+ "\n [1] Yes"
				+ "\n [2] No"
				+ "\n ->");
		int choice = input.nextInt();
		if (choice ==  1) {
			reg.main(args);
			}
		else if (choice == 2) {
			System.exit(0);
		} 
		else {
			System.err.println("Something went wrong. Please try again.");
			}
		}
	}
catch(IOException e) {
	System.err.println("Something went wrong...");
		}
	}
}