package Marketplace;
import static java.nio.file.AccessMode.EXECUTE;
import static java.nio.file.AccessMode.READ;
import static java.nio.file.AccessMode.WRITE;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Scanner;
public class Register {
public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	
	try {
		FileSystem fs =  FileSystems.getDefault();
		Path filePath = fs.getPath("C:\\Users\\jcbca\\Desktop\\Reb\\Java\\src\\Accounts.txt");
		filePath.getFileSystem().provider().checkAccess(filePath, READ, WRITE, EXECUTE);
		
		BasicFileAttributes attr = Files.readAttributes(filePath, BasicFileAttributes.class);
		
		System.out.print("Enter your name: ");
		String name = input.nextLine();
		System.out.println("!!NOTE: DO NOT SHOW YOUR PASSWORD TO SOMEONE ELSE!!");
		System.out.print("Enter your password: ");
		String password = input.nextLine();
		
		FileWriter writer = new FileWriter(filePath.toString(), true);
		writer.write(name +":" +password+ "\n");
		writer.close();
		
		System.out.println("Enter your role:"
				+ "\n [1]Buyer"
				+ "\n [2]Seller"
				+ "\n ->");
		int choice = input.nextInt();
		
		Object User = null;
		if (choice == 1) {
			User = UserRole.BUYER;
		}
		else if (choice == 2) {
			User = UserRole.SEllER;
		}
		else {
			System.err.println("Something went wrong. Please try again");
		}

		System.out.println("========================================================");
		System.out.println("Registered Successfully!");
		
		}
		catch(IOException e){
			System.err.println("Something went wrong...");
		}
	}
}