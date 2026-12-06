package scanner;
import java.util.Scanner;

public class demo3 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("enter your age:");
		int age =scan.nextInt();
		System.out.println("your age is: " + age);
		System.out.println("enter your height: ");
		float height =scan.nextFloat();
		System.out.println("your height is: " +height);
		scan.nextLine();
		System.out.println("enter your full Name :");
		String fname =scan.nextLine();
		System.out.println("your full name is :" + fname);
		
	}

}
