package calculator;

public class MyCalculator {
	
	public void calculate(int Num1, int Num2, ICalculator iCalculator) {
		
		int result = iCalculator.doOperation(Num1, Num2);
		System.out.println("result: " + result);
	}

}
