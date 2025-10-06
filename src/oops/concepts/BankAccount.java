package oops.concepts;

public class BankAccount {
	private String name;
	private String accNo;
	private String phone;
	private String email;
	private double balance;
	public String getName() {
		return name;
	}
	public String getAccNo() {
		return accNo;
	}
	public String getPhone() {
		return phone;
	}
	public String getEmail() {
		return email;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public double getBalance() {
		return this.balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	
	public void depositFunds(double amount) {
		if(this.balance > 0)
		System.out.println("The current balance is: " + this.balance);
		this.balance +=amount;
		if(this.balance > 0)
		System.out.println("The new balance is: " + this.balance);
	}
	
	public void withdrawFunds(double amount) {
		if(this.balance > 0)
			System.out.println("The current balance is: "+ this.balance);
		this.balance -= amount;
		if(this.balance > 0)
			System.out.println("The new balance is: " + this.balance);
		
	}
	
}
