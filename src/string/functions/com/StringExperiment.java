package string.functions.com;

public class StringExperiment {

	public static void main(String args[]) {
		String str = "Hello World";
		
		int length = str.length();
		System.out.println(length);
		System.out.println(str.charAt(0));
		System.out.println(str.charAt(length -1));
		
		System.out.println(str.contains("or"));
		System.out.println(str.endsWith("ld!"));
		
		System.out.println(str.indexOf('l'));
		System.out.println(str.indexOf('l',3));
		
		System.out.println(str.lastIndexOf('l'));
		System.out.println(str.lastIndexOf('l',8));
		
		
	}
}
