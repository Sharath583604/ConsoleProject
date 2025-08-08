package in.com.Bank;

import java.sql.PreparedStatement;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;
import java.util.Scanner;
import java.util.Random;

public class BankImplementation implements BankInterface {
	Scanner s = new Scanner(System.in);

	@Override
	public void createAccount(Account a) {

		try {
			String type = "Account Creation";
			String qry = "insert into bank.account values(?,?,?,?,?,?)";
			PreparedStatement pstmt = ConnectionClass.giveConnection().prepareStatement(qry);

			pstmt.setString(1, a.getAccnum());
			pstmt.setString(2, a.getAccname());
			pstmt.setString(3, a.getEmail());
			pstmt.setLong(4, a.getPhone());
			pstmt.setDouble(5, a.getInitialbalance());
			pstmt.setString(6, a.getPass());

			int res = pstmt.executeUpdate();
			if (res > 0) {
				System.out.println("Account created successfully " + a.getAccname());
				String Status = "Account created successfully";
				String details = null;
				LocalDateTime datetime = LocalDateTime.now();
				Transaction(type, Status, details, datetime, a.getAccnum());

			} else {
				System.out.println("Failed to create Account ");

			}

		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	@Override
	public void login(String email, String pass) {

		try {
			String qry = "select * from bank.account where email= ? and pass=?";
			PreparedStatement pstmt = ConnectionClass.giveConnection().prepareStatement(qry);

			pstmt.setString(1, email);
			pstmt.setString(2, pass);

			ResultSet res = pstmt.executeQuery();

			if (res.next()) {
				Account ref = new Account();
				ref.setAccnum(res.getString(1));
				ref.setAccname(res.getString(2));
				ref.setEmail(res.getString(3));
				ref.setPhone(res.getLong(4));
				ref.setInitialbalance(res.getDouble(5));
				ref.setPass(res.getString(6));
				displayMenu(ref);
			} else {
				System.out.println("invalid email or password");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
//			
		}

	}

	void displayMenu(Account ref) {
		while (true) {
			System.out.println();
			System.out.println("1. Withdraw");
			System.out.println("2. Deposit");
			System.out.println("3. Check Balance");
			System.out.println("4. Transaction Details");
			System.out.println("5. Account Details");
			System.out.println("6. Log Out");
			System.out.println("Enter the choice");
			int choice1 = s.nextInt();
			System.out.println();
			switch (choice1) {
			case 1:
				System.out.println("enter the amount to withdraw");
				double withamount = s.nextDouble();
				withdraw(withamount, ref);
				break;
			case 2:
				System.out.println("Enter the amount to deposit");
				double depamount = s.nextDouble();
				deposit(depamount, ref);
				break;
			case 3:
				checkBalance(ref);
				break;
			case 4:
				transactionDetails(ref);
				break;
			case 5: 
				accountDetails(ref);
				break;
			case 6:
				return;
			}
		}
	}

	private void accountDetails(Account ref) {
		
		
		try {
			String qry = "select * from bank.account where accnum =?";
			PreparedStatement pstmt = ConnectionClass.giveConnection().prepareStatement(qry);
			pstmt.setString(1, ref.getAccnum());
			ResultSet res = pstmt.executeQuery();
			

			if (res.next()) {
				System.out.println("+-------------------------------------------+");
				System.out.printf("| %-40s |\n", "Account Holder : " + ref.getAccname());
				System.out.printf("| %-40s |\n", "Account Number : " + ref.getAccnum());
				System.out.printf("| %-40s |\n", "Email          : " + ref.getEmail());
				System.out.printf("| %-40s |\n", "Phone          : " + ref.getPhone());
				System.out.printf("| %-40s |\n", "BALANCE AMOUNT : " + res.getDouble("Initialbalance"));
				System.out.println("+-------------------------------------------+");

			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void transactionDetails(Account ref) {

		try {
			String qry = "select * from bank.transaction where accnum =?";
			PreparedStatement pstmt = ConnectionClass.giveConnection().prepareStatement(qry);

			pstmt.setString(1, ref.getAccnum());

			ResultSet res = pstmt.executeQuery();

			int idWidth = 24;
			int typeWidth = 20;
			int detailsWidth = 27;
			int statusWidth = 30;
			int dateWidth = 23;

			String line = "+" + "-".repeat(idWidth) + "+" + "-".repeat(typeWidth) + "+" + "-".repeat(detailsWidth) + "+"
					+ "-".repeat(statusWidth) + "+" + "-".repeat(dateWidth) + "+";

			System.out.println(line);
			System.out.printf("| %-22s | %-18s | %-25s | %-28s | %-21s |\n", "Transaction_ID", "Type", "Details",
					"Status", "Date And Time");
			System.out.println(line);

			while (res.next()) {
				String id = res.getString(1);
				String type = res.getString(2);
				String details = res.getString(3) == null ? "-------" : res.getString(3);
				String status = res.getString(4);
				String date = res.getTimestamp(5).toString();

				System.out.printf("| %-22s | %-18s | %-25s | %-28s | %-20s |\n", id, type, details, status, date);
			}
			System.out.println(line);

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void deposit(double depoamount, Account ref) {

		try {
			String type = "Deposit";
			double amount = ref.getInitialbalance();
			if(depoamount>0) {
			amount = amount + depoamount;
			ref.setInitialbalance(amount);
			String qry = "update bank.account set Initialbalance=? where accnum=?";
			PreparedStatement pstmt = ConnectionClass.giveConnection().prepareStatement(qry);
			pstmt.setDouble(1, amount);
			pstmt.setString(2, ref.getAccnum());

			int res = pstmt.executeUpdate();
			if (res > 0) {
				String Status = "Deposit successfull";
				String details = depoamount + " rs";
				LocalDateTime datetime = LocalDateTime.now();
				Transaction(type, Status, details, datetime, ref.getAccnum());

				System.out.println("Amount Deposited Successfull");
			} else {
				
				System.out.println("Unsuccessfull");
			}
			}
			else {
				System.out.println("Invalid amount ");
				String Status = " Unsuccessfully";
				String details = "Invalid Amount";
				LocalDateTime datetime = LocalDateTime.now();
				Transaction(type, Status, details, datetime, ref.getAccnum());
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void withdraw(double withamount, Account ref) {
		try {
			String type = "Withdraw";
			double amount = ref.getInitialbalance();
			if (withamount <= amount && withamount>0) {
				amount = amount - withamount;
				ref.setInitialbalance(amount);
				String qry = "update bank.account set Initialbalance=? where accnum=?";
				PreparedStatement pstmt = ConnectionClass.giveConnection().prepareStatement(qry);

				pstmt.setDouble(1, amount);
				pstmt.setString(2, ref.getAccnum());

				int res = pstmt.executeUpdate();
				if (res > 0) {
					String Status = "Withdraw successfull";
					String details = withamount + " rs";
					LocalDateTime datetime = LocalDateTime.now();
					Transaction(type, Status, details, datetime, ref.getAccnum());
					System.out.println("Amount withdraw Successfull");
				} else {
					System.out.println("Unsuccessfull");
				}
			} else {
				String Status = " Unsuccessfully";
				String details = "inavlid amount";
				LocalDateTime datetime = LocalDateTime.now();
				Transaction(type, Status, details, datetime, ref.getAccnum());
				System.out.println("Invalid amount ");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void checkBalance(Account ref) {

		try {
			String qry = "select Initialbalance from bank.account where accnum=?";
			PreparedStatement pstmt;
			pstmt = ConnectionClass.giveConnection().prepareStatement(qry);
			pstmt.setString(1, ref.getAccnum());

			ResultSet res = pstmt.executeQuery();

			if (res.next()) {
				System.out.println("+-------------------------------------------+");
				System.out.printf("| %-40s |\n", "Account Holder : " + ref.getAccname());
				System.out.printf("| %-40s |\n", "Account Number : " + ref.getAccnum());
				System.out.printf("| %-40s |\n", "BALANCE AMOUNT : " + res.getDouble("Initialbalance"));
				System.out.println("+-------------------------------------------+");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void Transaction(String type, String status, String details, LocalDateTime datetime, String accnum) {

		try {

			long timestamp = System.currentTimeMillis();
			int random = new Random().nextInt(99999);
			String transID = "TXN" + timestamp + random;

			String qry = "insert into bank.transaction values(?,?,?,?,?,?)";
			PreparedStatement pstmt = ConnectionClass.giveConnection().prepareStatement(qry);

			pstmt.setString(1, transID);
			pstmt.setString(2, type);
			pstmt.setString(3, details);
			pstmt.setString(4, status);
			pstmt.setTimestamp(5, Timestamp.valueOf(datetime));
			pstmt.setString(6, accnum);

			int res = pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
