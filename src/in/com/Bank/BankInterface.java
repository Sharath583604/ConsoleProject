package in.com.Bank;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;

public interface BankInterface {
	void createAccount(Account a);

	void login(String email, String pass);

	void deposit(double depoamount, Account ref);

	void withdraw(double withamount, Account ref);

	void checkBalance(Account ref);
	
	void Transaction(String type,String status,String details,LocalDateTime datetime,String accnum);

}
