
public class Main {

	public static void main(String[] args) {

		for (int i = 1; i <= 5; i++) {
			LPAStudent s = new LPAStudent("00" + i, switch (i) {
			case 1 -> "Mary";
			case 2 -> "Shubha";
			case 3 -> "Anisha";
			case 4 -> "Tester";
			case 5 -> "Admin";
			default -> "None";
			}, "10/02/2020", "Java Masterclass");

			System.out.println(s);

		}
		for (int i = 1; i <= 5; i++) {
			Student s = new Student("00" + i, switch (i) {
			case 1 -> "Mary";
			case 2 -> "Shubha";
			case 3 -> "Anisha";
			case 4 -> "Tester";
			case 5 -> "Admin";
			default -> "None";
			}, "10/02/2020", "Java Masterclass");

			System.out.println(s);

		}

	}
}
