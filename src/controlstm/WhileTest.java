package controlstm;

import java.math.BigInteger;

public class WhileTest {
	
	public static void main(String[] args) {
		
		// 5! = 5 x 4 x 3 x 2 = 120
		
		int n = 4546;
		BigInteger fact = BigInteger.valueOf(1);
		
		while(n > 1) {
			fact = fact.multiply(BigInteger.valueOf(n));
			n--;
		}
		
		System.out.println("Result = "+fact);
		
		
	}

}
