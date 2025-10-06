package employee.oops.inheritance;

public class WorkerMain {

	public static void main(String args[]) {
		Worker worker = new Worker();
		System.out.println(worker.getClass().getSimpleName());

		
		Employee emp = new Employee(12345, "20/07/2025");
		System.out.println(emp.getAge());
		System.out.println(emp.getClass().getSimpleName());
		
		SalariedEmployee se = new SalariedEmployee(1111,"30/03/2025");
		se.collectPay();
		System.out.println(se.getAge());
		System.out.println(se.getClass().getSimpleName());

	}
}
