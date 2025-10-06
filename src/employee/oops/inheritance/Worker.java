package employee.oops.inheritance;

public class Worker {
	
	private int CURRENT_YEAR = 2025;
	private String name;
	private String birthDate;
	private String endDate;
	
	public Worker() {
		this("Shubha", "20/07/1990");
	}
	public Worker(String name, String birthDate) {
		this.name = name;
		this.birthDate = birthDate;
	}
	
	public int getAge() {
		String birthYear = birthDate.substring(6);
		int birthYear1 = Integer.parseInt(birthYear);
		int age = CURRENT_YEAR - birthYear1;
		return age;
	}
	
	public double collectPay() {
		double pay = 1000;
		return pay;
	}
	
	public void terminate(String endDate) {
		System.out.println("The worker has been terminated as on "+ endDate);
		this.endDate = endDate;
	}
	
	
	

}
