package oops.concepts;

public class StudentPojo {

	private String id;
	private String name;
	private String dob;
	private String classList;
	
	public StudentPojo(String id, String name, String dob, String classList) {
		this.id = id;
		this.name = name;
		this.dob = dob;
		this.classList = classList;
	}

	@Override
	public String toString() {
		return "StudentPojo [id=" + id + ", name=" + name + ", dob=" + dob + ", classList=" + classList + "]";
	}

	
	
	
	
	
}
