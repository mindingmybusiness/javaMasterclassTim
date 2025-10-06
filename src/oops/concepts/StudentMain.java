package oops.concepts;

public class StudentMain {
	
	public static void main(String args[]) {
		for(int i=1;i<=5;i++) {
			StudentPojo s = new StudentPojo("1CE08EC"+i,
					switch(i) {
					case 1 -> "Mary";
					case 2 -> "Donald";
					case 3 -> "Harry";
					case 4 -> "Melissa";
					case 5 -> "Anisha";
					default -> "Anonymous";
					},
					"5/11/1990",
					"Masterclass Java");
			
			System.out.println(s);
		}
	}

}
