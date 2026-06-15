package oops;

public class ImmutableTest {
	
	/*
	 * ------------------- immutable objects ----------------
	 * # if we cant change original/initial value of object at runtime is known as immutable
	 *   object and respective class is called immutable class.
	 *   
	 *   e.g.
	 *     String,Integer, Long,Float etc.
	 *     
	 *   #-------------------- mutable --------------
	 *   # if we can edit/change original value of object at runtime.
	 *   
	 *     e.g.
	 *     StringBuffer, StringBuilder
	 *   
	 */
	
	
	public static void main(String[] args) {
		
		
		   String s = "Hello"; // s[Hello]
		  // String s1 = " Hari"; 
		
		     s.concat(" Hari");
		   
		   System.out.println(s);
		   
		   
		   StringBuffer  sb = new StringBuffer("Hello"); //sb[Hello Hari]
		   
		     sb.append(" Hari");
		     
		     System.out.println(sb);
		   
		
	}
	

}
