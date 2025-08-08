package in.com.Bank;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	static int count = 586;

	public static void main(String[] args) {

		BankInterface bi = new BankImplementation();

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println();
			System.out.println("1. Create Account");
			System.out.println("2. Login");
			System.out.println("3. Exit");
			System.out.println("Enter the choice");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				Account acc = new Account();
				System.out.println("enter the Account name");
				acc.setAccname(sc.next());
				System.out.println("enter the email");
				acc.setEmail(sc.next());
				System.out.println("enter the Phone number");
				long phone = sc.nextLong();
				acc.setPhone(phone);
				System.out.println("enter the Password");
				acc.setPass(sc.next());
				System.out.println("Enter the intial balance to deposit");
				acc.setInitialbalance(sc.nextDouble());
				String num = String.valueOf(phone);
				String firstpart = num.substring(2, 6);
				String Accnum = (count) + "00010" + (firstpart);
				acc.setAccnum(Accnum);
				bi.createAccount(acc);
				break;

			case 2:
				System.out.println("Enter the Email");
				String email = sc.next();
				System.out.println("Enter the Password");
				String pass = sc.next();
				bi.login(email, pass);
				break;

			case 3:
				System.out.println("Thank you ");
				System.exit(0);

			case 7:

			}
		}
	}

}
