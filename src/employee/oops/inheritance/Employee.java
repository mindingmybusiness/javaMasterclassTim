package employee.oops.inheritance;

public class Employee extends Worker{
	private long employeeId;
	private String hireDate;
	
	public Employee(long employeeId, String hireDate) {
		this.employeeId = employeeId;
		this.hireDate = hireDate;
	}

}
