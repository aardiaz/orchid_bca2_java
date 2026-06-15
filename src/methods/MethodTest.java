package methods;

public class MethodTest {
	
	public static void main(String[] args) {
		
		//sum();
		//printTable(879);
		 int sum = getSumOf1To100();
		 System.out.println("Sum of 100 numbers = "+sum);
		 
		 System.out.println("Smallest Value = "+getSmallestValue(676, 768));
		 
		 
	}
	
	
	//1. no return type with no arguments
	static void sum() {
		
		int x = 343;
		int y = 4545;
		
		int s = x + y;
		System.out.println("Sum  = "+s);
	}
	//2. no return with arguments
	static void  printTable(int n) {
		
		for(int i=1; i<=10; i++) {
			System.out.println(n+" x "+i+" = "+(n*i));
		}
	}
	
   //3. return type with no arguments
	static int getSumOf1To100() {
		
		  int s = 0;
		  for(int i=1; i<=100; i++) {
			  s += i;
		  }
		  
		  return s;
	}
	
	//4. return type with arguments
	static int getSmallestValue(int x, int y) {
		
//		 if(x < y)
//			 return x;
//		 
//		 return y;
		return  (x < y)? x : y;
	}

}
