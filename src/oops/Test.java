package oops;

public class Test {
	
	public static void main(String[] args) {
		
		//represent Math book
		
		Book  b1 = new Book();
		
		b1.id = 3434;
		b1.name = "Math";
		b1.author = "C.M. Joshi";
		b1.price = 9000;
		
		b1.printBook();
		
		System.gc();//calling garbage collector
		
	}
	
	/*
	 *  Q>
	 *     1. Car
	 *     2. Student
	 *     3. Rectangle
	 *     4. Laptop
	 */

}
