package string.functions.com;

public class StringManipulation {
	
	
	public static void main(String args[]) {
		String dateOfBirth = "20/07/1990";
		int startingIndex = dateOfBirth.indexOf("1990");
		System.out.println("Starting index = " + startingIndex);
		System.out.println("Birth year = " + dateOfBirth.substring(startingIndex));
		System.out.println(dateOfBirth.subSequence(startingIndex,8));
		System.out.println("Month" + dateOfBirth.substring(3, 5));
		String newDate = dateOfBirth.join("-", "17","11","1990"); 
		System.out.println("New date = " + newDate);
		
		newDate = "17".concat("/").concat("11").concat("/").concat("1990");
		System.out.println("Newdate " + newDate);
		System.out.println("newDate = " + newDate.replace('/','-'));
		System.out.println("-".repeat(10).indent(3));
	}
	
	

}
