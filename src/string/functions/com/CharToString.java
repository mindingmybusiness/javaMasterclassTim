package string.functions.com;

public class CharToString {
	
	public static void main(String args[]) {
		System.out.println(charToString('r'));
		System.out.println(stringToChar("null"));
		
	}

	public static String charToString(char c) {
		return Character.toString(c);
	}
	public static char[] stringToChar(String str) {
		return str.toCharArray();
	}
}
