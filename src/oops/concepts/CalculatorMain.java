package oops.concepts;

public class CalculatorMain {
	public static void main(String args[]) {
		SimpleCalculator calci = new SimpleCalculator();
		calci.setFirstNumber(12);
		calci.setSecondNumber(9);
		System.out.println(calci.getAdditionResult());
		System.out.println(calci.getSubtractionResult());
		System.out.println(calci.getMultiplicationResult());
		System.out.println(calci.getDivisionResult());
	}

}
