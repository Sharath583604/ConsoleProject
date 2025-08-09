package in.com.Bank;

public class Account {

	private String accnum;
	private String accname;
	private String email;
	
	private long phone;
	private String pass;
	private double initialbalance;

	public void setAccname(String accname) {
		this.accname = accname;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public void setPass(String pass) {
		this.pass = pass;
	}

	public void setAccnum(String accnum) {
		this.accnum = accnum;
	}

	public void setInitialbalance(double amount) {
		this.initialbalance = amount;
	}

	public String getAccnum() {
		return accnum;
	}

	public String getAccname() {
		return accname;
	}

	public String getEmail() {
		return email;
	}

	public long getPhone() {
		return phone;
	}

	public String getPass() {
		return pass;
	}

	public double getInitialbalance() {
		return initialbalance;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return getAccname() + " " + getEmail() + " " + getPhone() + " " + getPass() + " " + getInitialbalance() + " "
				+ getAccnum();
	}

}
