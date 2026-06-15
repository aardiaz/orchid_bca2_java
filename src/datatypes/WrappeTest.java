package datatypes;

public class WrappeTest {
	/*
	 *  ---------------- Wrapper Classes -----------------
	 *   # every primitive data types has their own respective
	 *     class is known as wrapper class.
	 *     
	 *   # Wrapper class contains in-build methods use to processing
	 *     primitive data.
	 *     
	 *       Primitive Type     Wrapper Class
	 *     -----------------   ----------------
	 *     		byte`				Byte
	 *          short				Short
	 *          int					Integer
	 *          long				Long
	 *          float				Float
	 *          double				Double
	 *          char				Character
	 *          boolean             Boolean    
	 *       
	 */
	
	  public static void main(String[] args) {
		
		  int x = 3434;
		  Integer k = 9898;
		 
		  
		  float dd = 3443.8778f;
		  Float nn = dd;
		   
		  System.out.println(Integer.toBinaryString(9000));
		  System.out.println(Integer.toOctalString(9000));
		  System.out.println(Integer.toHexString(9000));
	}

}
