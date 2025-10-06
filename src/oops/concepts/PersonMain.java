package oops.concepts;

public class PersonMain {
	
	public static void main(String args[]) {
		Person person = new Person();
		person.setFirstName("Shubha");
		person.setLastName("Chakrala");
		person.setAge(15);
		System.out.println(person.isTeen());
		person.setAge(34);
		System.out.println(person.isTeen());
		System.out.println(person.getFullName());
		System.out.println(person.getAge());
	}

}
