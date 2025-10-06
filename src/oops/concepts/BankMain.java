package oops.concepts;

public class BankMain {

	public static void main(String args[]) {
		BankAccount account = new BankAccount();
		account.setAccNo("12345");
		account.setEmail("shubha@gmail.com");
		account.setBalance(1000);
		account.setName("shubha");
		account.setPhone("0192484940");
		
		account.depositFunds(500);
		account.withdrawFunds(100);
	}
}
