package Lists;

import java.util.ArrayList;
import java.util.Collections;

class Person implements Comparable<Person>{
	
	private String name;
	private Integer age;

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	@Override
	public String toString() {
		return "Person [name=" + name + "] [age=" + age + "]";
	}

	@Override
	public int compareTo(Person o) {
		if(o.name.equals(this.name)) {
			return age.compareTo(o.age);
		}
		else {
			return name.compareTo(o.name);
		}
		
	}

}

public class PersonMain{
	public static void main(String args[]) {
		ArrayList<Person> people = new ArrayList<>();
		people.add(new Person("Shubha", 35));
		people.add(new Person("Vinay",38));
		people.add(new Person("Veena", 25));
		people.add(new Person("Mridul", 15));
		people.add(new Person("Megha", 45));
		people.add(new Person("Prakruthi",02));
		
		System.out.println(people);
		//The below code does not compile because of comparable interface
		Collections.sort(people);
		System.out.println(people);
		
//		String name1= "True";
//		String name2 = "False";
//		String name3 = "False";
//		
//		int comp = name1.compareTo(name2);
//		System.out.println(comp);
//		comp = name2.compareTo(name1);
//		System.out.println(comp);
//		comp = name2.compareTo(name3);
//		System.out.println(comp);
	}
}

