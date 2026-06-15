package oops;

public class StringTest {
	
	
	public static void main(String[] args) {
		
		String s = "orchid international college";
		
		System.out.println(s.length());
		
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		
		System.out.println(s.substring(5,10));
		System.out.println(s.substring(7,20));
		
		System.out.println(s.substring(21,28));
		
		System.out.println(s.substring(7));
		
		
		String s1 = "Hello";
		String s2 = "Nepal";
		
		System.out.println(s1.equals(s2));
		
		String s3 = "nepal";
		System.out.println(s2.equals(s3));
		
		System.out.println(s2.equalsIgnoreCase(s3));
		
		System.out.println(s2 == s3);
		
		String s4 = new String("nepal");
		System.out.println(s3.equals(s4));
		
		System.out.println(s3 == s4);
		
	}

}
