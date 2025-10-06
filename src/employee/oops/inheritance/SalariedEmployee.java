package employee.oops.inheritance;

public class SalariedEmployee extends Employee {
	public SalariedEmployee(long employeeId, String hireDate) {
		super(employeeId, hireDate);
		// TODO Auto-generated constructor stub
	}

	private double annualSalary;
	private boolean isRetired = false;
	
	public void retire() {
		System.out.println("The employee has been retired as on today");
	}

}
